package system.assistance.modules.credential.infrastructure.in.web.dto.request.permission;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdatePermissionRequest(
    @Size(max = 80, message = "El nombre no debe superar los 80 caracteres")
    @Pattern(regexp = ".*\\S.*", message = "El nombre no puede estar vacío")
    String name,

    @Size(max = 255, message = "La descripción no debe superar los 255 caracteres")
    String description,

    @Size(max = 80, message = "El módulo no debe superar los 80 caracteres")
    @Pattern(regexp = ".*\\S.*", message = "El módulo no puede estar vacío")
    String module,

    @Size(max = 80, message = "La acción no debe superar los 80 caracteres")
    @Pattern(regexp = ".*\\S.*", message = "La acción no puede estar vacía")
    String action,

    Boolean active
) {
}
