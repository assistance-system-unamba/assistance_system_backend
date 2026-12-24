package system.assistance.modules.attendance.application.ports.in.notification;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification.SendNotificationRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.AssignNotificationResponse;

import java.util.UUID;

public interface SendNotificationUseCase {
    AssignNotificationResponse send(UUID notificationId, SendNotificationRequest request);
}
