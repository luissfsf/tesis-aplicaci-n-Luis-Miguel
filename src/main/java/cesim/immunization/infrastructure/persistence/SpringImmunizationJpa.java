package cesim.immunization.infrastructure.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringImmunizationJpa extends JpaRepository<ImmunizationEntity, Long> {
    List<ImmunizationEntity> findByPatientId(Long patientId);
}
