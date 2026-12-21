package system.assistance.modules.credential.application.services.permission;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.ports.in.permission.DeletePermissionUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.model.Permission;

import java.util.UUID;

@Service
public class DeletePermissionService implements DeletePermissionUseCase {
    private final PermissionRepositoryPort permissionRepository;

    public DeletePermissionService(PermissionRepositoryPort permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public void delete(UUID id) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "El permiso no existe"
                ));

        permissionRepository.delete(permission);
    }
}
