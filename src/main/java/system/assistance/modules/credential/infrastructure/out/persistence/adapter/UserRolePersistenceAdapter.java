package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.credential.application.ports.out.UserRoleRepositoryPort;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.UserEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.UserRoleEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.RoleJpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.UserJpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.UserRoleJpaRepository;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public class UserRolePersistenceAdapter implements UserRoleRepositoryPort {

    private final UserRoleJpaRepository userRoleJpaRepository;
    private final UserJpaRepository userJpaRepository;
    private final RoleJpaRepository roleJpaRepository;

    public UserRolePersistenceAdapter(
        UserRoleJpaRepository userRoleJpaRepository,
        UserJpaRepository userJpaRepository,
        RoleJpaRepository roleJpaRepository
    ) {
        this.userRoleJpaRepository = userRoleJpaRepository;
        this.userJpaRepository = userJpaRepository;
        this.roleJpaRepository = roleJpaRepository;
    }

    @Override
    public void assignRole(UUID userId, UUID roleId) {
        assignRoles(userId, Set.of(roleId));
    }

    @Override
    public void assignRoles(UUID userId, Set<UUID> rolesId) {
        UserEntity user = userJpaRepository.getReferenceById(userId);

        List<UserRoleEntity> entities = rolesId.stream().map(
            roleId -> {
                UserRoleEntity entity = new UserRoleEntity();
                entity.setUser(user);
                entity.setRole(roleJpaRepository.getReferenceById(roleId));
                return entity;
            }
        ).toList();
        userRoleJpaRepository.saveAll(entities);
    }

    @Override
    public Set<UUID> findRoleIdsByUserId(UUID userId) {
        return userRoleJpaRepository.findRoleIdsByUserId(userId);
    }
}
