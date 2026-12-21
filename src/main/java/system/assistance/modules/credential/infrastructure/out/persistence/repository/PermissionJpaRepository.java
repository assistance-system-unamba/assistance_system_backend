package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.PermissionEntity;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, UUID> {
    Optional<PermissionEntity> findByCode(String code);

    boolean existsByCode(String code);

    @Query("""
        SELECT p.code
        FROM PermissionEntity p
        WHERE p.code IN :codes
        """)
    Set<String> findExistingCodes(@Param("codes") Set<String> codes);

    boolean existsByIdAndActiveTrue(UUID permissionId);
}
