package system.assistance.modules.attendance.infrastructure.in.web.dto.response;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record SendNotificationResponse(
    UUID notificationId,
    List<UUID> notifiedUserIds,
    List<Map<String, String>> notNotifiedUserIds
){}
