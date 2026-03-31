package cesim.vaccine.domain.usecases;

import cesim.vaccine.domain.entities.Vaccine;
import cesim.vaccine.domain.repositories.VaccineRepository;

public class CreateVaccineUseCase {

    private final VaccineRepository repository;

    public CreateVaccineUseCase(VaccineRepository repository) {
        this.repository = repository;
    }

    public Vaccine execute(Vaccine vaccine) {
        return repository.save(vaccine);
    }
}
