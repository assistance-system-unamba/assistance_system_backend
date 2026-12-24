package system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification;

import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResponse(
    UUID id,
    String title,
    String message,
    String type,
    Boolean read,
    UUID attendanceId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
