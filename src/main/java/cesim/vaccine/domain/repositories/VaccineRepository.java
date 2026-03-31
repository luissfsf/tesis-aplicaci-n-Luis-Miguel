package cesim.vaccine.domain.repositories;

import java.util.List;
import java.util.Optional;

import cesim.vaccine.domain.entities.Vaccine;

public interface VaccineRepository {
    Vaccine save(Vaccine vaccine);
    Optional<Vaccine> findById(Long id);
    List<Vaccine> findAll();
}
