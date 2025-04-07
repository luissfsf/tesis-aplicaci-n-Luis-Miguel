package cesim.individuals.application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cesim.individuals.domain.usecases.SearchCodeSystemUsecase;
import cesim.individuals.domain.usecases.dependencies.SearchCodeSystemService;  


@Configuration
class UsecaseConfiguration {
    @Bean
    SearchCodeSystemUsecase searchCodeSystemUsecase(
        SearchCodeSystemService searchCodeSystemService) {
        return new SearchCodeSystemUsecase(searchCodeSystemService);
    }

}