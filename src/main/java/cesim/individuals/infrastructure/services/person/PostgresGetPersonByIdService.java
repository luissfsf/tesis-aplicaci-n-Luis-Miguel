package cesim.individuals.infrastructure.services.person;

import cesim.individuals.domain.entities.Person;
import cesim.individuals.infrastructure.models.PersonModel;
import cesim.individuals.infrastructure.repository.PersonRepository;

public class PostgresGetPersonByIdService {
    private final PersonRepository personRepository;

    public PostgresGetPersonByIdService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Person getById(String id) {
        PersonModel model = personRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found with id: " + id));
        return model.getResource();
    }
}
