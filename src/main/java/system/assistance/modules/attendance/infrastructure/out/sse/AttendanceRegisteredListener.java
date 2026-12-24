package system.assistance.modules.attendance.infrastructure.out.sse;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import system.assistance.modules.attendance.application.ports.out.SseNotificationPort;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.sse.AttendanceRegisteredEvent;

@Component
public class AttendanceRegisteredListener {

    private final SseNotificationPort sseNotificationPort;

    public AttendanceRegisteredListener(
            SseNotificationPort sseNotificationPort
    ) {
        this.sseNotificationPort = sseNotificationPort;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handle(AttendanceRegisteredEvent event) {

        sseNotificationPort.send(
                event.userId(),
                "attendance-registered",
                event.data()
        );
    }
}