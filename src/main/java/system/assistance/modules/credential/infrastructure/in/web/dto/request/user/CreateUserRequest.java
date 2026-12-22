package system.assistance.modules.credential.infrastructure.in.web.dto.request.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateUserRequest(
    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo electrónico no es válido")
    @Size(max = 60, message = "El correo no debe superar los 60 caracteres")
    String email,

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, max = 72, message = "La contraseña debe contener entre 8 y 72 caracteres")
    String password,

    @NotNull(message = "El estado es obligatorio")
    Boolean state,

    @NotNull(message = "El identificador de la persona es obligatorio")
    UUID personId
) {
}
