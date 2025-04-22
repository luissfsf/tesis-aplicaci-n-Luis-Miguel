package cesim.individuals.infrastructure.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import cesim.individuals.infrastructure.repository.models.PatientModel;
import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(
        name = "Patients",
        description = "The patients related service"
)
@RepositoryRestResource(path = "Patients")
public interface PatientRepository extends CrudRepository<PatientModel, String>, PagingAndSortingRepository<PatientModel, String> {
    @RestResource(exported = true)
    Page<PatientModel> findAll(Specification<PatientModel> spec, Pageable pageable);
}
