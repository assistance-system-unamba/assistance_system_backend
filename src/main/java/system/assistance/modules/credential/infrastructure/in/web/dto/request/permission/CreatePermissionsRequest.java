package system.assistance.modules.credential.infrastructure.in.web.dto.request.permission;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreatePermissionsRequest(
        @NotEmpty(message = "Debe proporcionar al menos un permiso")
        @Size(max = 100, message = "Solo se permiten 100 permisos por solicitud")
        List<@NotNull @Valid CreatePermissionRequest> permissions
){
}
