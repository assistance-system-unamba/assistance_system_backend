package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.PermissionApplicationMapper;
import system.assistance.modules.credential.application.ports.in.permission.ListPermissionUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

import java.util.List;

@Service
public class ListPermissionService implements ListPermissionUseCase {

    private final PermissionRepositoryPort permissionRepositoryPort;

    public ListPermissionService(PermissionRepositoryPort permissionRepositoryPort) {
        this.permissionRepositoryPort = permissionRepositoryPort;
    }

    @Override
    public List<PermissionResponse> findAll() {
        return permissionRepositoryPort.findAll().stream().map(PermissionApplicationMapper::toResponse).toList();
    }
}
