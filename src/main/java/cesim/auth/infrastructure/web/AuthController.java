package cesim.auth.infrastructure.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cesim.auth.domain.repositories.RoleRepository;
import cesim.auth.domain.repositories.UserRepository;
import cesim.auth.infrastructure.persistence.RoleEntity;
import cesim.auth.infrastructure.persistence.UserEntity;
import cesim.auth.infrastructure.security.JwtService;
import cesim.auth.infrastructure.web.dto.LoginRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager,
                          UserRepository userRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // 🔐 LOGIN
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(auth);

        List<String> roles = auth.getAuthorities().stream()
                .map(granted -> granted.getAuthority())
                .collect(Collectors.toList());

        Object principal = auth.getPrincipal();
        String token = null;
        if (principal instanceof org.springframework.security.core.userdetails.UserDetails userDetails) {
            token = jwtService.generateToken(userDetails);
        }

        Map<String, Object> body = new HashMap<>();
        body.put("username", request.getUsername());
        body.put("roles", roles);
        body.put("token", token);
        body.put("message", "Autenticado correctamente.");

        return ResponseEntity.ok(body);
    }

    // 🧩 REGISTER — solo ROLE_ADMIN puede crear nuevos usuarios
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserEntity user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity.badRequest().body("Debe especificar username y password");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 🔍 Resolver roles desde la base de datos
        Set<RoleEntity> attachedRoles = user.getRoles().stream()
            .map(role -> {
                if (role.getId() != null && role.getId() > 0) {
                    return roleRepository.findById(role.getId())
                            .orElseThrow(() -> new RuntimeException("No existe rol con id " + role.getId()));
                } else if (role.getName() != null && !role.getName().isBlank()) {
                    return roleRepository.findByName(role.getName())
                            .orElseThrow(() -> new RuntimeException("No existe rol con nombre " + role.getName()));
                } else {
                    throw new RuntimeException("Rol inválido, debe tener id o name");
                }
            })
            .collect(Collectors.toSet());

        user.setRoles(attachedRoles);
        userRepository.save(user);

        return ResponseEntity.ok("Usuario registrado exitosamente.");
    }
}
