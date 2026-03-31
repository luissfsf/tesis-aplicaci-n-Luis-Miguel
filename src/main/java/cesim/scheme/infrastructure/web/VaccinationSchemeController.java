package cesim.scheme.infrastructure.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cesim.scheme.domain.entities.VaccinationScheme;
import cesim.scheme.domain.repositories.VaccinationSchemeRepository;
import cesim.scheme.domain.usecases.CreateVaccinationSchemeUseCase;
import cesim.scheme.domain.usecases.DisableVaccinationSchemeUseCase;
import cesim.scheme.domain.usecases.UpdateVaccinationSchemeUseCase;

@RestController
@RequestMapping("/api/schemes")
public class VaccinationSchemeController {

    private final CreateVaccinationSchemeUseCase createUseCase;
    private final UpdateVaccinationSchemeUseCase updateUseCase;
    private final DisableVaccinationSchemeUseCase disableUseCase;
    private final VaccinationSchemeRepository repository;

    public VaccinationSchemeController(
            CreateVaccinationSchemeUseCase createUseCase,
            UpdateVaccinationSchemeUseCase updateUseCase,
            DisableVaccinationSchemeUseCase disableUseCase,
            VaccinationSchemeRepository repository) {
        this.createUseCase = createUseCase;
        this.updateUseCase = updateUseCase;
        this.disableUseCase = disableUseCase;
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody VaccinationScheme scheme) {
        try {
            return new ResponseEntity<>(createUseCase.execute(scheme), HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping
    public List<VaccinationScheme> getAll() {
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody VaccinationScheme scheme) {
        try {
            return updateUseCase.execute(id, scheme)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PatchMapping("/{id}/disable")
    public ResponseEntity<VaccinationScheme> disable(@PathVariable Long id) {
        return disableUseCase.execute(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
