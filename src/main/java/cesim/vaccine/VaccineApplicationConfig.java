package cesim.vaccine;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cesim.vaccine.domain.repositories.VaccineRepository;
import cesim.vaccine.domain.usecases.CreateVaccineUseCase;

@Configuration
public class VaccineApplicationConfig {

    @Bean
    public CreateVaccineUseCase createVaccineUseCase(VaccineRepository repository) {
        return new CreateVaccineUseCase(repository);
    }
}
