package system.assistance.modules.credential.application.ports.in.role;

import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.RoleResponse;

import java.util.List;

public interface ListRoleUseCase {
    List<RoleResponse> execute();
}
