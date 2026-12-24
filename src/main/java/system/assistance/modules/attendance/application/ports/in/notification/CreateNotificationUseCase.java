package system.assistance.modules.attendance.application.ports.in.notification;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification.CreateNotificationRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.NotificationResponse;

public interface CreateNotificationUseCase {
    NotificationResponse create(CreateNotificationRequest request);
}
