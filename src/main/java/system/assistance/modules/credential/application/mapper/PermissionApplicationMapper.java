package system.assistance.modules.credential.application.mapper;

import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;

public final class PermissionApplicationMapper {
    public static PermissionResponse toResponse(Permission permission) {
        return new PermissionResponse(
            permission.getId(),
            permission.getCode(),
            permission.getName(),
            permission.getDescription(),
            permission.getModule(),
            permission.getAction(),
            permission.getActive(),
            permission.getCreatedAt(),
            permission.getUpdatedAt()
        );
    }

    public static Permission toDomain(CreatePermissionRequest request){
        return new Permission(
                null,
            request.code(),
            request.name(),
            request.description(),
            request.module(),
            request.action(),
            null,
            null,
            null
        );
    }
}
