package system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record RegisterRequest(
        @NotNull(message = "El tipo de asistencia es obligatorio")
        AttendanceType attendanceType,

        @NotNull(message = "La fecha de asistencia es obligatoria")
        LocalDateTime date,

        @NotBlank(message = "El código de tarjeta o DNI es obligatorio")
        @Size(max = 36, message = "El código de tarjeta no debe superar los 36 caracteres")
        String identifier,

        @NotBlank(message = "El código del lector es obligatorio")
        @Size(max = 45, message = "El código del lector no debe superar los 45 caracteres")
        String readerCode
) {
        public enum AttendanceType {
                ENTRADA,
                SALIDA,
                MIXTO
        }
}