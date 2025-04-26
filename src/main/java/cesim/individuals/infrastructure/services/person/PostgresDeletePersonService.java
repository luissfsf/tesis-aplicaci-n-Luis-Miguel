package cesim.individuals.infrastructure.services.person;

import cesim.individuals.infrastructure.repository.PersonRepository;

public class PostgresDeletePersonService {
    private final PersonRepository personRepository;

    public PostgresDeletePersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public void delete(String id) {
        if (!personRepository.existsById(id)) {
            throw new IllegalArgumentException("person not found with id: " + id);
        }
        personRepository.deleteById(id);
    }
}
