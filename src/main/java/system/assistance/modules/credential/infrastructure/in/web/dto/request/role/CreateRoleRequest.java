package system.assistance.modules.credential.infrastructure.in.web.dto.request.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateRoleRequest(
    @NotBlank(message = "El nombre del rol es obligatorio")
    @Size(max = 80, message = "El nombre no debe superar los 80 caracteres")
    String name,

    @Size(max = 250, message = "La descripción no debe superar los 250 caracteres")
    String description
) {
}
