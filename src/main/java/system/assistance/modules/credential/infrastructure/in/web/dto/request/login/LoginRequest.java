package system.assistance.modules.credential.infrastructure.in.web.dto.request.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El correo electronico no es valido")
        String email,

        @NotBlank(message = "la contraseña es obligatorio")
        String password
) {
}
