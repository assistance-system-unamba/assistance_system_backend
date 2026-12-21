package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionsResponse;

import java.util.List;

public interface CreatePermissionsUseCase {
    PermissionsResponse execute(CreatePermissionsRequest request);
}
