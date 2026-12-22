package system.assistance.modules.attendance.application.ports.out;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.domain.model.Attendance;

import java.util.UUID;

public interface SseNotificationPort {
    SseEmitter subscribe(UUID userId);

    void send(UUID userId, String eventName, Attendance attendance);

    void sendToAll(String eventName, Attendance attendance);
}
