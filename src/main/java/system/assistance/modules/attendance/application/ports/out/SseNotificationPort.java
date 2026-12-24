package system.assistance.modules.attendance.application.ports.out;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.domain.model.Attendance;

import java.util.UUID;

public interface SseNotificationPort {
    SseEmitter subscribe(UUID userId);

   <T> void send(UUID userId, String eventName, T data);

    <T> void sendToAll(String eventName, T data);
}
