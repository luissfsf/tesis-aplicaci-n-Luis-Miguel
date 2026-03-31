package cesim.individuals.domain.usecases.person.dependencies;

import org.springframework.stereotype.Service;
@Service
public interface DeletePersonService {
    void delete(String id);
}
