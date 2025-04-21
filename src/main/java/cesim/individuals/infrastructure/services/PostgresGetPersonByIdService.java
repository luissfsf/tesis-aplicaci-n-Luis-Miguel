package cesim.individuals.infrastructure.services;

import cesim.individuals.domain.entities.Person;
import cesim.individuals.infrastructure.repository.PersonRepository;
import cesim.individuals.infrastructure.repository.models.PersonModel;

public class PostgresGetPersonByIdService {
    private final PersonRepository personRepository;

    public Person getById(String id) {
        PersonModel model = personRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found with id: " + id));
        return model.getResource();
    }
}
