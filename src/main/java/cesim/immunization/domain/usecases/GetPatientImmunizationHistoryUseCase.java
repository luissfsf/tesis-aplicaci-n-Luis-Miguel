package cesim.immunization.domain.usecases;

import cesim.immunization.domain.entities.Immunization;
import cesim.immunization.domain.repositories.ImmunizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetPatientImmunizationHistoryUseCase {

    private final ImmunizationRepository repository;

    public GetPatientImmunizationHistoryUseCase(ImmunizationRepository repository) {
        this.repository = repository;
    }

    public List<Immunization> execute(Long patientId) {
        return repository.findByPatientId(patientId);
    }
}
