package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.PermissionApplicationMapper;
import system.assistance.modules.credential.application.ports.in.permission.UpdatePermissionUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.UpdatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

import java.util.UUID;

@Service
public class UpdatePermissionService implements UpdatePermissionUseCase {

    private final PermissionRepositoryPort permissionRepository;

    public UpdatePermissionService(
            PermissionRepositoryPort permissionRepository
    ) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public PermissionResponse update(UUID id, UpdatePermissionRequest request) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "El permiso no existe"
                ));

        if (request.name() != null) {
            permission.setName(request.name().trim());
        }

        if (request.description() != null) {
            permission.setDescription(request.description());
        }

        if (request.module() != null) {
            permission.setModule(request.module().trim());
        }

        if (request.action() != null) {
            permission.setAction(request.action().trim());
        }

        if (request.active() != null) {
            permission.setActive(request.active());
        }

        Permission updated = permissionRepository.save(permission);

        return PermissionApplicationMapper.toResponse(updated);
    }
}
