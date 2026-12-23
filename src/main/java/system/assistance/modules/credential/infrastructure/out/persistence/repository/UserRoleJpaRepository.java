package system.assistance.modules.credential.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.UserRoleEntity;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface UserRoleJpaRepository extends JpaRepository<UserRoleEntity, UUID> {

    List<UserRoleEntity> findByUser_Id(UUID userId);

    List<UserRoleEntity> findByRole_Id(UUID roleId);

    Optional<UserRoleEntity> findByUser_IdAndRole_Id(
            UUID userId,
            UUID roleId
    );

    boolean existsByUser_IdAndRole_Id(
            UUID userId,
            UUID roleId
    );

    void deleteByUser_IdAndRole_Id(
            UUID userId,
            UUID roleId
    );

    @Query("""
        SELECT ur.role.id FROM UserRoleEntity ur
        WHERE ur.user.id = :userId
    """)
    Set<UUID> findRoleIdsByUserId(@Param("userId") UUID userId);
}
