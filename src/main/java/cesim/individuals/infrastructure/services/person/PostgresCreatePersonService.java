package cesim.individuals.infrastructure.services.person;

import cesim.individuals.domain.entities.Person;
import cesim.individuals.infrastructure.repository.PersonRepository;
import cesim.individuals.infrastructure.repository.models.PersonModel;

public class PostgresCreatePersonService {
    final PersonRepository personRepository;

    public Person create(Person person) {
        PersonModel model = PersonModel.builder()
                .resource(person)
                .status(PersonModel.Status.ACTIVE) 
                .build();
        PersonModel savedModel = personRepository.save(model);
        return savedModel.getResource();
    }
}
