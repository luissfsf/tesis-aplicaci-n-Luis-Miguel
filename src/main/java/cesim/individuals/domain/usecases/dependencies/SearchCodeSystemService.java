package cesim.individuals.domain.usecases.dependencies;

import cesim.individuals.domain.entities.CodeSystem;
import cesim.individuals.domain.utils.Page;
import cesim.individuals.domain.utils.Pageable;

public interface SearchCodeSystemService {
    Page<CodeSystem> search(Pageable pageable, String query);
}
