package system.assistance.modules.credential.infrastructure.in.web.dto.request.user;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;
import java.util.UUID;

public record AssignRolRequest(
    @NotEmpty(message = "Debe seleccionar al menos un rol")
    @Size(max = 100, message = "Puede asignar hasta {max} permisos")
    Set<@NotNull(message = "El identificador del rol es obligatorio") UUID> rolesIds
) {
}
