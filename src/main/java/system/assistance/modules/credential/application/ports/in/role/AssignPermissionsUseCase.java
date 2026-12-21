package system.assistance.modules.credential.application.ports.in.role;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.role.AssignPermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.AssignPermissionsResponse;

import java.util.UUID;

public interface AssignPermissionsUseCase {
    AssignPermissionsResponse execute(UUID roleId, AssignPermissionsRequest request);
}
