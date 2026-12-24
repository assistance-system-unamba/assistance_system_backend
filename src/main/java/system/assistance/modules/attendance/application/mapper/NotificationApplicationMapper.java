package system.assistance.modules.attendance.application.mapper;

import system.assistance.modules.attendance.domain.model.Notification;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.NotificationResponse;

public class NotificationApplicationMapper {
    public static NotificationResponse toResponse(Notification notification) {
        return new NotificationResponse(
            notification.getId(),
            notification.getTitle(),
            notification.getMessage(),
            notification.getType(),
            notification.getRead(),
            notification.getAttendanceId(),
            notification.getCreatedAt(),
            notification.getUpdatedAt()
        );
    }
}
