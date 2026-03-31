package cesim.scheme.domain.usecases;

import cesim.scheme.domain.repositories.VaccinationSchemeRepository;
import cesim.scheme.domain.entities.VaccinationScheme;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class DisableVaccinationSchemeUseCase {

    private final VaccinationSchemeRepository repository;

    public DisableVaccinationSchemeUseCase(VaccinationSchemeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Optional<VaccinationScheme> execute(Long id) {
        return repository.findById(id).map(scheme -> {
            scheme.setActive(false);
            return repository.save(scheme);
        });
    }
}
