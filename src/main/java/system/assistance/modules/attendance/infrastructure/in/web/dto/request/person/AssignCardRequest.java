package system.assistance.modules.attendance.infrastructure.in.web.dto.request.person;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record AssignCardRequest(
        @NotBlank(message = "El codigo del lector es obligatorio")
        @Size(max = 36, message = "El código de tarjeta no debe superar los 36 caracteres")
        String readerCode
) {
}
