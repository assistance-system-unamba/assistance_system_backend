package system.assistance.modules.credential.application.mapper;

import system.assistance.modules.credential.domain.model.Role;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.RoleResponse;

public final class RoleApplicationMapper {
    public static RoleResponse toResponseDto(Role role){
        return new RoleResponse(
                role.getId(),
                role.getName(),
                role.getDescription(),
                role.getActive(),
                role.getCreatedAt(),
                role.getUpdatedAt()
        );
    }
}
