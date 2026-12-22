package system.assistance.modules.attendance.application.services.notification;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.in.notification.SubscribeNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.SseNotificationPort;

import java.util.UUID;

@Service
public class SubcribeService implements SubscribeNotificationUseCase {

    private final SseNotificationPort sseNotificationPort;

    public SubcribeService(SseNotificationPort sseNotificationPort) {
        this.sseNotificationPort = sseNotificationPort;
    }

    @Override
    public SseEmitter execute(UUID userId) {
        return sseNotificationPort.subscribe(userId);
    }
}
