package system.assistance.modules.attendance.infrastructure.in.web.dto.response.sse;

import java.time.LocalDateTime;
import java.util.UUID;

public record AttendanceRegisteredEvent(
        UUID userId,
        SendNotificationResponse data
) {

}
