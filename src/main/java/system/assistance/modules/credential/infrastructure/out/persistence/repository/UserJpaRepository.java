package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.UserEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.projection.AuthorizationProjection;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<UserEntity> findByPersonId(UUID personId);

    boolean existsByPersonId(UUID personId);

    @Query("""
    SELECT DISTINCT
        r.name AS roleName,
        p.code AS permissionCode,
        p.active AS permissionActive
    FROM UserRoleEntity ur
    JOIN ur.role r
    LEFT JOIN RolePermissionEntity rp ON rp.role = r
    LEFT JOIN rp.permission p
    WHERE ur.user.id = :userId
        AND ur.user.state = true
        AND r.active = true
    """)
    List<AuthorizationProjection> findAuthorizationByUserId(@Param("userId") UUID userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<UserEntity> findForUpdateByEmail(String email);

    boolean existsByIdAndStateTrue(UUID id);

    @Query("""
        SELECT u.id
        FROM UserEntity u
        WHERE u.personId = :personId
    """)
    Optional<UUID> findUserIdByPersonId(@Param("personId") UUID personId);
}
