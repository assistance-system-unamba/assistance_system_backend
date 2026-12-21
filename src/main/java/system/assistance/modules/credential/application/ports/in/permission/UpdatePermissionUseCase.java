package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.UpdatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

import java.util.UUID;

public interface UpdatePermissionUseCase {
    PermissionResponse update(UUID id, UpdatePermissionRequest request);
}
