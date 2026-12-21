package system.assistance.modules.credential.application.services.role;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.RoleApplicationMapper;
import system.assistance.modules.credential.application.ports.in.role.CreateRoleUseCase;
import system.assistance.modules.credential.application.ports.out.RoleRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.DuplicateException;
import system.assistance.modules.credential.domain.model.Role;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.role.CreateRoleRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.RoleResponse;

import java.util.UUID;

@Service
public class CreateRoleService implements CreateRoleUseCase{

    private final RoleRepositoryPort roleRepositoryPort;

    public CreateRoleService(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public RoleResponse execute(CreateRoleRequest request) {
        String name = request.name().trim();

        if (roleRepositoryPort.existsByName(name)) {
            throw new DuplicateException("El nombre del rol ya existe");
        }

        Role role = new Role(
                UUID.randomUUID(),
                name,
                request.description(),
                true,
                null,
                null
        );

        Role saved = roleRepositoryPort.save(role);

        return RoleApplicationMapper.toResponseDto(saved);
    }
}
