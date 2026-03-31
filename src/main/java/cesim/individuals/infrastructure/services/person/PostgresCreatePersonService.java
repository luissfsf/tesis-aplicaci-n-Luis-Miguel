package cesim.individuals.infrastructure.services.person;

import org.springframework.stereotype.Service;
import cesim.individuals.domain.entities.Person;
import cesim.individuals.infrastructure.models.PersonModel;
import cesim.individuals.infrastructure.repository.PersonRepository;
import cesim.individuals.domain.usecases.person.dependencies.CreatePersonService;

@Service
public class PostgresCreatePersonService implements CreatePersonService {
    final PersonRepository personRepository;

    public PostgresCreatePersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Person create(Person person) {
        PersonModel model = PersonModel.builder()
                .resource(person)
                .status(PersonModel.Status.ACTIVE) 
                .build();
        PersonModel savedModel = personRepository.save(model);
        return savedModel.getResource();
    }
}
