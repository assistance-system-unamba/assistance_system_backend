package system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record AssignNotificationResponse(
    UUID notificationId,
    List<UUID> notifiedUserIds,
    List<Map<String, String>> notNotifiedUserIds
){}
