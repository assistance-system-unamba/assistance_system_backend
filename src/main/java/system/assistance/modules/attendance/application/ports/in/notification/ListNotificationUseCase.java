package system.assistance.modules.attendance.application.ports.in.notification;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.NotificationResponse;

import java.util.List;

public interface ListNotificationUseCase {
    List<NotificationResponse> findAll(Boolean read);
}
