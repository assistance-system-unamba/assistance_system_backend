package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RoleEntity;

import java.util.Optional;
import java.util.UUID;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, UUID> {

    boolean existsByName(String name);

    boolean existsByIdAndActiveTrue(UUID id);

    Optional<RoleEntity> findByName(String rolName);
}
