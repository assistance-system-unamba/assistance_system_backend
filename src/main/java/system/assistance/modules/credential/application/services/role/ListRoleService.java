package system.assistance.modules.credential.application.services.role;

import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.RoleApplicationMapper;
import system.assistance.modules.credential.application.ports.in.role.ListRoleUseCase;
import system.assistance.modules.credential.application.ports.out.RoleRepositoryPort;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.RoleResponse;

import java.util.List;

@Service
public class ListRoleService implements ListRoleUseCase {

    private final RoleRepositoryPort roleRepositoryPort;

    public ListRoleService(RoleRepositoryPort roleRepositoryPort) {
        this.roleRepositoryPort = roleRepositoryPort;
    }

    @Override
    public List<RoleResponse> execute() {
        return roleRepositoryPort.findAll()
                .stream()
                .map(RoleApplicationMapper::toResponseDto)
                .toList();
    }
}
