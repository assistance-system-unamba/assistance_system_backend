package system.assistance.modules.attendance.infrastructure.in.web.dto.request.person;

import jakarta.validation.constraints.*;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;

import java.util.UUID;

public record CreatePersonRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 60)
        String name,

        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(max = 60)
        String lastName,

        @NotBlank(message = "El DNI es obligatorio")
        @Pattern(
                regexp = "[0-9]{8}",
                message = "El DNI debe contener 8 dígitos"
        )
        String dni,

        @Size(max = 36)
        String cardCode,

        String imageUrl,

        @Size(max = 1)
        String gender,

        @Size(max = 11)
        String phoneNumber,

        @NotBlank(message = "El tipo de persona es obligatorio")
        @Size(max = 80)
        String type,

        @Size(max = 60)
        String occupation,

        @NotBlank(message = "EL correo es obligatorio")
        @Email(message = "El correo electronico no es valido")
        String email,

        @NotBlank(message = "La contraseña es obligatorio")
        @Size(min = 8, max = 80)
        String password,

        String career,
        String faculty,
        StudentState state,
        String code

) {
}
