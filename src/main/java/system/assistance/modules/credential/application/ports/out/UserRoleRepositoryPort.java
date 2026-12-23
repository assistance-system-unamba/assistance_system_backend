package system.assistance.modules.credential.application.ports.out;

import java.util.Set;
import java.util.UUID;

public interface UserRoleRepositoryPort {
   void assignRole(UUID userId, UUID roleId);

   void assignRoles(UUID userId, Set<UUID> rolesId);

   Set<UUID> findRoleIdsByUserId(UUID userId);
}
