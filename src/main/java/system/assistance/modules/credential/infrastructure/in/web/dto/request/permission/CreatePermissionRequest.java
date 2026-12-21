package system.assistance.modules.credential.infrastructure.in.web.dto.request.permission;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreatePermissionRequest(

        @NotBlank(message = "El código es obligatorio")
        @Size(max = 80, message = "El código no debe superar los 80 caracteres")
        @Pattern(
                regexp = "^[A-Z][A-Z0-9_]*$",
                message = "El código debe contener mayúsculas, números o guiones bajos"
        )
        String code,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre no debe superar los 80 caracteres")
        String name,

        @Size(max = 255, message = "La descripción no debe superar los 255 caracteres")
        String description,

        @NotBlank(message = "El módulo es obligatorio")
        @Size(max = 80, message = "El módulo no debe superar los 80 caracteres")
        String module,

        @NotBlank(message = "La acción es obligatoria")
        @Size(max = 80, message = "La acción no debe superar los 80 caracteres")
        String action
) {
}
