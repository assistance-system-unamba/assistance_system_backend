package system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateNotificationRequest(
        @NotBlank(message = "El título es obligatorio")
        @Size(max = 100, message = "El título no debe superar los 100 caracteres")
        String title,

        @NotBlank(message = "El mensaje es obligatorio")
        @Size(max = 255, message = "El mensaje no debe superar los 255 caracteres")
        String message,

        @NotBlank(message = "El tipo de notificación es obligatorio")
        @Size(max = 45, message = "El tipo no debe superar los 45 caracteres")
        String type,

        UUID attendanceId
) {
}
