package cesim.auth.domain.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cesim.auth.infrastructure.persistence.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
}
