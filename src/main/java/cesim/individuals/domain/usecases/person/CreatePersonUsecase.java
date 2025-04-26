package cesim.individuals.domain.usecases.person;

import java.util.concurrent.CompletableFuture;

import cesim.individuals.domain.entities.Person;
import cesim.individuals.domain.usecases.person.dependencies.CreatePersonService;
import cesim.individuals.domain.usecases.Usecase;


    public class CreatePersonUsecase implements Usecase<CreatePersonUsecase.Input, CreatePersonUsecase.Output> {
    final CreatePersonService personService;

    public CreatePersonUsecase (CreatePersonService personService) {
        this.personService = personService;
    }

    @Override
    public CompletableFuture<CreatePersonUsecase.Output> execute(CreatePersonUsecase.Input request) {
        return CompletableFuture.supplyAsync(() -> {
            Person createdPerson = personService.create(request.person());
            return new Output(createdPerson);
        });
    }

    public static record Input(Person person) {
    }

    public static record Output(Person person) {
    }
}

