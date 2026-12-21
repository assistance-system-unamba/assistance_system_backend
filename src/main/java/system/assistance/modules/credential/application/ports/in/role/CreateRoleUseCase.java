package system.assistance.modules.credential.application.ports.in.role;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.role.CreateRoleRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.RoleResponse;

public interface CreateRoleUseCase {
    RoleResponse execute(CreateRoleRequest request);
}
