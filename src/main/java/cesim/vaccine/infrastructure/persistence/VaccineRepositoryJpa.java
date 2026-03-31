package cesim.vaccine.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import cesim.vaccine.domain.entities.Vaccine;
import cesim.vaccine.domain.repositories.VaccineRepository;
import cesim.vaccine.domain.usecases.exceptions.DuplicateResourceException;
import lombok.NonNull;

@Repository
public class VaccineRepositoryJpa implements VaccineRepository {

    private final SpringVaccineJpa jpa;

    public VaccineRepositoryJpa(SpringVaccineJpa jpa) {
        this.jpa = jpa;
    }

   @Override
public Vaccine save(Vaccine vaccine) {
    // 🔎 Validación: comprobar si ya existe una vacuna activa con el mismo nombre
    Optional<VaccineEntity> existing = jpa.findByVaccineNameIgnoreCaseAndActiveTrue(
        vaccine.getVaccineName().trim()
    );

    if (existing.isPresent() && (vaccine.getId() == null || 
        !existing.get().getId().equals(vaccine.getId()))) {
        // Evita crear duplicados incluso si cambia el ID
        throw new DuplicateResourceException(
            "A vaccine with the name '" + vaccine.getVaccineName() + "' already exists."
        );
    }

    // 🧩 Continuar con el guardado normal
    VaccineEntity entity = new VaccineEntity();

    // Preservar el ID si está presente (en caso de actualización)
    entity.setId(vaccine.getId());
    entity.setVaccineName(vaccine.getVaccineName());
    entity.setRoute(vaccine.getRoute());
    entity.setAnatomicalSite(vaccine.getAnatomicalSite());
    entity.setAdministrationDate(vaccine.getAdministrationDate());
    entity.setActive(vaccine.isActive());

    VaccineEntity saved = jpa.save(entity);

    vaccine.setId(saved.getId());
    return vaccine;
}

    @Override
    public Optional<Vaccine> findById(@NonNull Long id) {
        return jpa.findById(id).map(e -> new Vaccine(
            e.getId(),
            e.getVaccineName(),
            e.getRoute(),
            e.getAnatomicalSite(),
            e.getAdministrationDate(),
            e.isActive()
        ));
    }

    @Override
    public List<Vaccine> findAll() {
        return jpa.findAll(Sort.by(Sort.Direction.ASC, "id")).stream()
            .map(e -> new Vaccine(
                e.getId(),
                e.getVaccineName(),
                e.getRoute(),
                e.getAnatomicalSite(),
                e.getAdministrationDate(),
                e.isActive()
            )).toList();
    }
}
