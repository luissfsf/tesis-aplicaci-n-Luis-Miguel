package cesim.individuals.application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cesim.individuals.domain.usecases.CreatePersonUsecase;
import cesim.individuals.domain.usecases.DeletePersonUsecase;
import cesim.individuals.domain.usecases.GetPersonByIdUsecase;
import cesim.individuals.domain.usecases.SearchPersonUsecase;
import cesim.individuals.domain.usecases.UpdatePersonUsecase;
import cesim.individuals.domain.usecases.dependencies.CreatePersonService;
import cesim.individuals.domain.usecases.dependencies.DeletePersonService;
import cesim.individuals.domain.usecases.dependencies.GetPersonByIdService;
import cesim.individuals.domain.usecases.dependencies.SearchPersonService;  
import cesim.individuals.domain.usecases.dependencies.UpdatePersonService;


@Configuration
class UsecaseConfiguration {
    @Bean
    SearchPersonUsecase searchPersonUsecase(
        SearchPersonService searchPersonService) {
        return new SearchPersonUsecase(searchPersonService);
    }
    @Bean 
    CreatePersonUsecase createPersonUsecase(CreatePersonService createPersonService) {
        return new CreatePersonUsecase(createPersonService);
    }
    @Bean 
    UpdatePersonUsecase updatePersonUsecase(UpdatePersonService updatePersonService) {
        return new UpdatePersonUsecase(updatePersonService);
    }
    @Bean
    GetPersonByIdUsecase getPersonByIdUsecase(GetPersonByIdService getPersonByIdService) {
        return new GetPersonByIdUsecase(getPersonByIdService);
    }
    @Bean 
    DeletePersonUsecase deletePersonUsecase(DeletePersonService deletePersonService) {
        return new DeletePersonUsecase(deletePersonService);
    }
}