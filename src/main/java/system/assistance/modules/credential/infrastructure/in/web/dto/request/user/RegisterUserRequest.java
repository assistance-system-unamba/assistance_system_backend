package system.assistance.modules.credential.infrastructure.in.web.dto.request.user;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
public record RegisterUserRequest(
        @NotNull(message = "Los datos personales son obligatorios")
        @Valid
        PersonData person,

        @Valid
        StudentData student,

        @NotNull(message = "Los datos de la cuenta son obligatorios")
        @Valid
        AccountData account
) {
    public record PersonData(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min=2, max = 60)
        String name,

        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(min=5, max = 60)
        String lastName,

        @NotBlank(message = "El DNI es obligatorio")
        @Pattern(regexp = "[0-9]{8}", message = "El DNI debe contener 8 dígitos")
        String dni,

        @NotBlank(message = "El género es obligatorio")
        @Pattern(regexp = "[MF]", message = "El género debe ser M o F")
        String gender,

        @Pattern(regexp = "[0-9]{9}", message = "El celular debe contener 9 dígitos")
        String phoneNumber,

        @NotNull(message = "El tipo de persona es obligatorio")
        RegistrationType type,

        @Size(max = 60, message = "La ocupación no debe superar los 60 caracteres")
        String occupation
    ){}

    public record StudentData(
        @NotBlank(message = "La carrera es obligatoria")
        @Size(max = 60)
        String career,

        @NotBlank(message = "La facultad es obligatoria")
        @Size(max = 60)
        String faculty,

        StudentState state,

        @NotBlank(message = "El código de estudiante es obligatorio")
        @Pattern(regexp = "[0-9]{6}", message = "El código debe contener 6 dígitos")
        String code

    ) {}

    public record AccountData(
        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo electrónico no es válido")
        @Size(max = 60)
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, max = 80)
        String password
    ) {}

    public enum RegistrationType {
        ESTUDIANTE,
        VISITANTE
    }

    public enum StudentState {
        ESTUDIANTE,
        EGRESADO
    }
}
