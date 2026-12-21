package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RolePermissionEntity;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface RolePermissionJpaRepository extends JpaRepository<RolePermissionEntity, UUID> {
    @Query("""
        SELECT rp.permission.id
        FROM RolePermissionEntity rp
        WHERE rp.role.id = :roleId
        """)
    Set<UUID> findPermissionIdsByRoleId(@Param("roleId") UUID roleId);
}
