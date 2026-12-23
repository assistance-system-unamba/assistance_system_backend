package system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;
import java.util.UUID;

public record SendNotificationRequest(
        @NotEmpty(message = "Debe seleccionar al menos un usuario")
        @Size(max = 10, message = "Puede asignar hasta {max} usuarios")
        Set<@NotNull(message = "El identificador del usuario es obligatorio") UUID> userIds
) {
}
