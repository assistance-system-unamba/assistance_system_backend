package system.assistance.modules.attendance.application.ports.in.notification;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.NotificationResponse;

import java.util.UUID;

public interface GetNotificationUseCase {
    NotificationResponse getById(UUID notificationId);
}
