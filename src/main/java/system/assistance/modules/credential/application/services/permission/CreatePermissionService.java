package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.PermissionApplicationMapper;
import system.assistance.modules.credential.application.ports.in.permission.CreatePermissionUseCase;
import system.assistance.modules.credential.application.ports.in.permission.CreatePermissionsUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.DuplicateException;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

import java.util.List;

@Service
public class CreatePermissionService implements CreatePermissionUseCase {

    private final PermissionRepositoryPort permissionRepository;

    public CreatePermissionService(PermissionRepositoryPort permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public PermissionResponse execute(CreatePermissionRequest request) {

        if(permissionRepository.existsByCode(request.code()) || request.code().isEmpty()){
            throw new DuplicateException("El codigo ya existe");
        }
        Permission permission = PermissionApplicationMapper.toDomain(request);
        permission.setActive(true);

        Permission saved = permissionRepository.save(permission);

        return PermissionApplicationMapper.toResponse(saved);
    }
}
