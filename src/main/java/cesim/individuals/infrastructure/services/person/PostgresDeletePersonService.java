package cesim.individuals.infrastructure.services.person;

import org.springframework.stereotype.Service;
import cesim.individuals.infrastructure.repository.PersonRepository;
import cesim.individuals.domain.usecases.person.dependencies.DeletePersonService;

@Service
public class PostgresDeletePersonService implements DeletePersonService {

    private final PersonRepository personRepository;

    public PostgresDeletePersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public void delete(String id) {
        if (!personRepository.existsById(id)) {
            throw new IllegalArgumentException("person not found with id: " + id);
        }
        personRepository.deleteById(id);
    }
}
