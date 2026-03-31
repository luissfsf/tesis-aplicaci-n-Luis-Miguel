package cesim.scheme.domain.usecases;

import cesim.scheme.domain.entities.VaccinationScheme;
import cesim.scheme.domain.repositories.VaccinationSchemeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UpdateVaccinationSchemeUseCase {

    private final VaccinationSchemeRepository repository;

    public UpdateVaccinationSchemeUseCase(VaccinationSchemeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Optional<VaccinationScheme> execute(Long id, VaccinationScheme updatedScheme) {
        return repository.findById(id).map(existing -> {
            existing.setName(updatedScheme.getName());
            existing.setDescription(updatedScheme.getDescription());
            existing.setDoses(updatedScheme.getDoses());
            existing.setAgeRange(updatedScheme.getAgeRange());
            return repository.save(existing);
        });
    }
}
