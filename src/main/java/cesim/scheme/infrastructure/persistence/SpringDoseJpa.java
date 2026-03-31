package cesim.scheme.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDoseJpa extends JpaRepository<DoseEntity, Long> {
}
