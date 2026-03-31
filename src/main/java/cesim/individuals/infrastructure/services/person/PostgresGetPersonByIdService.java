package cesim.individuals.infrastructure.services.person;

import org.springframework.stereotype.Service;
import cesim.individuals.domain.entities.Person;
import cesim.individuals.domain.usecases.person.dependencies.GetPersonByIdService;
import cesim.individuals.infrastructure.models.PersonModel;
import cesim.individuals.infrastructure.repository.PersonRepository;

@Service
public class PostgresGetPersonByIdService implements GetPersonByIdService {
    private final PersonRepository personRepository;

    public PostgresGetPersonByIdService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public Person getById(String id) {
        PersonModel model = personRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found with id: " + id));
        return model.getResource();
    }
}
