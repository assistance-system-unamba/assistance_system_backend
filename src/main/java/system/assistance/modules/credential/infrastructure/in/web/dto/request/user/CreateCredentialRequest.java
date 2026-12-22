package system.assistance.modules.credential.infrastructure.in.web.dto.request.user;

import jakarta.validation.constraints.*;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;

public record CreateCredentialRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min=2, max=60, message = "Escribe un nombre valido")
        String name,

        @NotBlank(message = "El apellido es obligatorio")
        @Size(min=5, max=60, message = "Ingre un apellido valido")
        String lastName,

        @NotBlank(message = "El DNI es obligatorio")
        @Pattern(regexp = "[0-9]{8}", message = "Ingrese un DNI valido")
        String dni,

        @NotBlank(message = "El genero es obligatorio")
        @Pattern(regexp = "[MF]", message = "Ingrese un genero válido como M o F")
        String gender,

        @NotBlank(message = "El tipo de person es obligatorio")
        @Size(min=5, max=80, message = "Ingrese el tipo de persona valida")
        String typePerson,

        @Pattern(regexp = "[0-9]{9}", message ="Ingrese un numero de celular valido")
        String phoneNumber,

        @Size(min=5, max = 60, message = "Ingrese una carrera válida")
        String career,

        @Size(min=5, max = 60, message = "Ingrese una facultad valida")
        String faculty,

        StudentState state,

        @Pattern(regexp = "[0-9]{6}", message = "Ingrese un codigo de estudiante valido")
        String code,

        @NotBlank(message = "EL correo es obligatorio")
        @Email(message = "El correo electronico no es valido")
        String email,

        @NotBlank(message = "La contraseña es obligatorio")
        @Size(min = 8, max = 80)
        String password
) {
}
