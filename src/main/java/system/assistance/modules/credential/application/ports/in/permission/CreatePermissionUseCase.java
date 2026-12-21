package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

public interface CreatePermissionUseCase {
    PermissionResponse execute(CreatePermissionRequest request);
}
