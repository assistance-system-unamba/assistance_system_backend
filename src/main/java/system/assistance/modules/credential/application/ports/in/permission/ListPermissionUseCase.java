package system.assistance.modules.credential.application.ports.in.permission;

import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

import java.util.List;

public interface ListPermissionUseCase {
    List<PermissionResponse> findAll();
}
