package system.assistance.modules.attendance.infrastructure.in.web.dto.request.person;

import jakarta.validation.constraints.*;

import java.util.UUID;

public record CreatePersonRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 60, message = "El nombre no debe superar los 60 caracteres")
        String name,

        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(max = 60, message = "Los apellidos no deben superar los 60 caracteres")
        String lastName,

        @NotBlank(message = "El DNI es obligatorio")
        @Pattern(regexp = "[0-9]{8}", message = "El DNI debe contener 8 dígitos")
        String dni,

        @Size(max = 36, message = "El código de tarjeta no debe superar los 36 caracteres")
        String cardCode,

        @Pattern(regexp = "[MF]", message = "El género debe ser M o F")
        String gender,

        @Pattern(regexp = "[0-9]{9,11}", message = "El teléfono debe contener entre 9 y 11 dígitos")
        String phoneNumber,

        @NotBlank(message = "El tipo de persona es obligatorio")
        @Size(max = 80, message = "El tipo no debe superar los 80 caracteres")
        String type,

        @Size(max = 60, message = "La ocupación no debe superar los 60 caracteres")
        String occupation,

        UUID studentId
) {
}
