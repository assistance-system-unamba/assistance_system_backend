package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.credential.application.mapper.PermissionApplicationMapper;
import system.assistance.modules.credential.application.ports.in.permission.GetPermissionUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

import java.util.UUID;

@Service
public class GetPermissionService implements GetPermissionUseCase{

    private final PermissionRepositoryPort permissionRepository;

    public GetPermissionService(PermissionRepositoryPort permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public PermissionResponse getById(UUID id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "El permiso no existe"
                ));

        return PermissionApplicationMapper.toResponse(permission);
    }
}
