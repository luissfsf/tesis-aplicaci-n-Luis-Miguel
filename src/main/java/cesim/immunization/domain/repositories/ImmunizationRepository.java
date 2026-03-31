package cesim.immunization.domain.repositories;

import java.util.List;
import java.util.Optional;

import cesim.immunization.domain.entities.Immunization;

public interface ImmunizationRepository {
    Immunization save(Immunization immunization);
    Optional<Immunization> findById(Long id);
    List<Immunization> findAll();
    List<Immunization> findByPatientId(Long patientId);
}
