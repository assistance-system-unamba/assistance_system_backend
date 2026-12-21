package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.credential.application.ports.out.RolePermissionRepositoryPort;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RoleEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RolePermissionEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.PermissionJpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.RoleJpaRepository;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.RolePermissionJpaRepository;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public class RolePermissionRepositoryPersistenceAdapter implements RolePermissionRepositoryPort {

    private final RolePermissionJpaRepository rolePermissionRepository;
    private final RoleJpaRepository roleRepository;
    private final PermissionJpaRepository permissionRepository;

    public RolePermissionRepositoryPersistenceAdapter(
        RolePermissionJpaRepository rolePermissionRepository,
        RoleJpaRepository roleRepository,
        PermissionJpaRepository permissionRepository
    ) {
        this.rolePermissionRepository = rolePermissionRepository;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    public void assignPermission(UUID roleId, UUID permissionId) {
        assignPermissions(roleId, Set.of(permissionId));
    }

    @Override
    public void assignPermissions(UUID roleId, Set<UUID> permissionIds) {

        RoleEntity role = roleRepository.getReferenceById(roleId);

        List<RolePermissionEntity> entities = permissionIds.stream()
                .map(permissionId -> {
                    RolePermissionEntity entity = new RolePermissionEntity();
                    entity.setRole(role);
                    entity.setPermission(permissionRepository.getReferenceById(permissionId));
                    return entity;
                })
                .toList();

        rolePermissionRepository.saveAll(entities);
    }

    @Override
    public Set<UUID> findPermissionIdsByRoleId(UUID roleId) {
        return rolePermissionRepository.findPermissionIdsByRoleId(roleId);
    }
}
