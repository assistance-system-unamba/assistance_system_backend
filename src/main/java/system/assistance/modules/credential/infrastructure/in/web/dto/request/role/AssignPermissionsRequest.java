package system.assistance.modules.credential.infrastructure.in.web.dto.request.role;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;
import java.util.UUID;

public record AssignPermissionsRequest(
        @NotEmpty(message = "Debe seleccionar al menos un permiso")
        @Size(max = 100, message = "Puede asignar hasta {max} permisos")
        Set<@NotNull(message = "El identificador del permisos es obligatorio") UUID> permissions
) {
}
