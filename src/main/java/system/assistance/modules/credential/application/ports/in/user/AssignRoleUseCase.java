package system.assistance.modules.credential.application.ports.in.user;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.AssignRolRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.AssignRoleResponse;

import java.util.UUID;

public interface AssignRoleUseCase {
    AssignRoleResponse assign(UUID userId, AssignRolRequest request);
}
