package system.assistance.modules.attendance.infrastructure.in.web.dto.request.student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;

public record CreateStudentRequest(
    @NotBlank(message = "La carrera profesional es obligatoria")
    @Size(max = 60, message = "La carrera no debe superar los 60 caracteres")
    String career,

    @Size(max = 60, message = "La facultad no debe superar los 60 caracteres")
    String faculty,

    StudentState state,

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo electrónico no es válido")
    @Size(max = 60, message = "El correo no debe superar los 60 caracteres")
    String email,

    @NotBlank(message = "El código de estudiante es obligatorio")
    @Pattern(regexp = "[0-9]{6}", message = "El código debe contener 6 dígitos")
    String code
) {
}
