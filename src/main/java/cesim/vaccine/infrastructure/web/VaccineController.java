package cesim.vaccine.infrastructure.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cesim.vaccine.domain.entities.Vaccine;
import cesim.vaccine.domain.repositories.VaccineRepository;
import cesim.vaccine.domain.usecases.CreateVaccineUseCase;

@RestController
@RequestMapping("/api/vaccines")
public class VaccineController {

    private final VaccineRepository repository;

    public VaccineController(VaccineRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Vaccine create(@RequestBody Vaccine vaccine) {
        CreateVaccineUseCase useCase = new CreateVaccineUseCase(repository);
        return useCase.execute(vaccine);
    }

    @GetMapping
    public List<Vaccine> listAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Vaccine getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Vaccine update(@PathVariable Long id, @RequestBody Vaccine updated) {
        Vaccine existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found: " + id));

        existing.setVaccineName(updated.getVaccineName());
        existing.setRoute(updated.getRoute());
        existing.setAnatomicalSite(updated.getAnatomicalSite());
        existing.setAdministrationDate(updated.getAdministrationDate());
        existing.setActive(updated.isActive());

        return repository.save(existing);
    }

    @PatchMapping("/{id}/disable")
    public Vaccine disable(@PathVariable Long id) {
        Vaccine existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found: " + id));

        existing.setActive(false);
        return repository.save(existing);
    }
}
