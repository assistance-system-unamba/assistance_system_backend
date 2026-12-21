package system.assistance.modules.credential.application.ports.out;

import java.util.Set;
import java.util.UUID;

public interface RolePermissionRepositoryPort {
    void assignPermission(UUID roleId, UUID permissionId);
    void assignPermissions(UUID roleId, Set<UUID> permissionIds);

    Set<UUID> findPermissionIdsByRoleId(UUID roleId);
}
