package cesim.auth.domain.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cesim.auth.infrastructure.persistence.RoleEntity;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByName(String name);
}
