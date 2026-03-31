package cesim.auth.infrastructure.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import cesim.auth.domain.repositories.RoleRepository;
import cesim.auth.domain.repositories.UserRepository;
import cesim.auth.infrastructure.persistence.RoleEntity;
import cesim.auth.infrastructure.persistence.UserEntity;

import java.util.Collections;

@Configuration
public class DataInitializer {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    @Transactional
    public void initDefaultAdmin() {
        System.out.println("? Verificando existencia de roles...");

        // ✅ Crear roles si no existen
        RoleEntity adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new RoleEntity(null, "ROLE_ADMIN")));

        RoleEntity doctorRole = roleRepository.findByName("ROLE_DOCTOR")
                .orElseGet(() -> roleRepository.save(new RoleEntity(null, "ROLE_DOCTOR")));

        System.out.println("? Verificando existencia del usuario admin...");

        // ✅ Crear admin si no existe
        if (userRepository.count() == 0) {
            System.out.println("? Creando usuario administrador por defecto...");
            UserEntity admin = new UserEntity();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setActive(true);
            admin.setRoles(Collections.singleton(adminRole)); // rol persistido

            userRepository.save(admin);
            System.out.println("✅ Usuario admin creado: admin / admin123");
        } else {
            System.out.println("ℹ️ Usuario admin ya existente, omitiendo creación.");
        }
    }
}
