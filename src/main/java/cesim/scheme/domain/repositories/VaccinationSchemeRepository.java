package cesim.scheme.domain.repositories;

import java.util.List;
import java.util.Optional;

import cesim.scheme.domain.entities.VaccinationScheme;

public interface VaccinationSchemeRepository {
    VaccinationScheme save(VaccinationScheme scheme);
    Optional<VaccinationScheme> findById(Long id);
    List<VaccinationScheme> findAll();
}
