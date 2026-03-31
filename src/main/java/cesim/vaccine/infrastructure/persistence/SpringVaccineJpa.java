package cesim.vaccine.infrastructure.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringVaccineJpa extends JpaRepository<VaccineEntity, Long> {

    Optional<VaccineEntity> findByVaccineNameIgnoreCase(String vaccineName);
    Optional<VaccineEntity> findByVaccineNameIgnoreCaseAndActiveTrue(String vaccineName);

}
