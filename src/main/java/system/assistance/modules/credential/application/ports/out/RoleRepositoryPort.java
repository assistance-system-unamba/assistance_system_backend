package system.assistance.modules.credential.application.ports.out;

import system.assistance.modules.credential.domain.model.Role;

public interface RoleRepositoryPort {
    Role save(Role rol);
}
