package system.assistance.modules.credential.application.services.role;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.credential.application.ports.in.role.AssignPermissionsUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.application.ports.out.RolePermissionRepositoryPort;
import system.assistance.modules.credential.application.ports.out.RoleRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.domain.model.Role;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.role.AssignPermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.AssignPermissionsResponse;

import java.util.*;

@Service
public class AssignPermissionsService implements AssignPermissionsUseCase {

    private final RolePermissionRepositoryPort rolePermissionRepositoryPort;
    private final RoleRepositoryPort roleRepository;
    private final PermissionRepositoryPort permissionRepository;

    public AssignPermissionsService(
        RolePermissionRepositoryPort rolePermissionRepositoryPort,
        RoleRepositoryPort roleRepository,
        PermissionRepositoryPort permissionRepository
    ) {
        this.rolePermissionRepositoryPort = rolePermissionRepositoryPort;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    @Transactional
    public AssignPermissionsResponse execute(UUID roleId, AssignPermissionsRequest request) {

        if (!roleRepository.existsById(roleId) || !roleRepository.isActive(roleId)) {
            throw new ResourceNotFoundException("El rol está deshabilitado o no existe");
        }

        Set<UUID> assignedIds = rolePermissionRepositoryPort.findPermissionIdsByRoleId(roleId);

        Set<UUID> toAssign = new HashSet<>();
        List<Map<String, String>> notAssigned = new ArrayList<>();

        for (UUID permissionId : request.permissions()) {

            if (!permissionRepository.existsByPermissionId(permissionId)) {
                notAssigned.add(Map.of(
                        "permissionId", permissionId.toString(),
                        "reason", "El permiso no existe"
                ));
                continue;
            }

            if (!permissionRepository.isActive(permissionId)) {
                notAssigned.add(Map.of(
                        "permissionId", permissionId.toString(),
                        "reason", "El permiso está deshabilitado"
                ));
                continue;
            }

            if (assignedIds.contains(permissionId)) {
                notAssigned.add(Map.of(
                        "permissionId", permissionId.toString(),
                        "reason", "El permiso ya está asignado"
                ));
                continue;
            }

            toAssign.add(permissionId);
        }

        if (!toAssign.isEmpty()) {
            rolePermissionRepositoryPort.assignPermissions(roleId, toAssign);
        }

        return new AssignPermissionsResponse(
                roleId,
                List.copyOf(toAssign),
                notAssigned
        );
    }
}
