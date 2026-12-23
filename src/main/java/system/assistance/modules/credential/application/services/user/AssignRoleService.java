package system.assistance.modules.credential.application.services.user;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.ports.in.user.AssignRoleUseCase;
import system.assistance.modules.credential.application.ports.out.RoleRepositoryPort;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.application.ports.out.UserRoleRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.AssignRolRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.AssignRoleResponse;

import java.util.*;

@Service
public class AssignRoleService implements AssignRoleUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final RoleRepositoryPort roleRepositoryPort;
    private final UserRoleRepositoryPort userRoleRepositoryPort;

    public AssignRoleService(
            UserRepositoryPort userRepositoryPort,
            RoleRepositoryPort roleRepositoryPort,
            UserRoleRepositoryPort userRoleRepositoryPort
    ) {
        this.userRepositoryPort = userRepositoryPort;
        this.roleRepositoryPort = roleRepositoryPort;
        this.userRoleRepositoryPort = userRoleRepositoryPort;
    }

    @Override
    public AssignRoleResponse assign(UUID userId, AssignRolRequest request) {

        if (!userRepositoryPort.existById(userId) || !userRepositoryPort.isActive(userId)) {
            throw new ResourceNotFoundException("El rol está deshabilitado o no existe");
        }

        Set<UUID> assignedIds = userRoleRepositoryPort.findRoleIdsByUserId(userId);

        Set<UUID> toAssign = new HashSet<>();
        List<Map<String, String>> notAssigned = new ArrayList<>();

        for (UUID roleId: request.rolesIds()){
            if (!roleRepositoryPort.existsById(roleId)) {
                notAssigned.add(Map.of(
                        "roleId", roleId.toString(),
                        "reason", "El rol no existe"
                ));
                continue;
            }

            if (!roleRepositoryPort.isActive(roleId)) {
                notAssigned.add(Map.of(
                        "roleId", roleId.toString(),
                        "reason", "El rol está deshabilitado"
                ));
                continue;
            }

            if (assignedIds.contains(roleId)) {
                notAssigned.add(Map.of(
                        "roleId", roleId.toString(),
                        "reason", "El rol ya está asignado"
                ));
                continue;
            }

            toAssign.add(roleId);
        }

        if(!toAssign.isEmpty()){
            userRoleRepositoryPort.assignRoles(userId, toAssign);
        }
        return new AssignRoleResponse(
                userId,
                List.copyOf(toAssign),
                notAssigned
        );
    }
}
