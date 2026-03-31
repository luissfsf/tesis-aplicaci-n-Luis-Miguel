package cesim.immunization;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cesim.immunization.domain.repositories.ImmunizationRepository;
import cesim.immunization.domain.usecases.CreateImmunizationUseCase;

@Configuration
public class ImmunizationApplicationConfig {

    @Bean
    public CreateImmunizationUseCase createImmunizationUseCase(ImmunizationRepository repository) {
        return new CreateImmunizationUseCase(repository);
    }
}
