package system.assistance.modules.attendance.infrastructure.out.sse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.out.SseNotificationPort;
import system.assistance.modules.attendance.domain.model.Attendance;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SseNotificationAdapter implements SseNotificationPort {

    private final Logger log = LoggerFactory.getLogger(SseNotificationAdapter.class);
    private final Map<UUID, Set<SseEmitter>> emitters = new ConcurrentHashMap<>();

    @Override
    public SseEmitter subscribe(UUID userId) {
        SseEmitter emitter = new SseEmitter(0L);

        addEmitter(userId, emitter);

        emitter.onCompletion(() -> removeEmitter(userId, emitter));

        emitter.onTimeout(() -> removeEmitter(userId, emitter));

        emitter.onError(error -> removeEmitter(userId, emitter));

        try{
            emitter.send(
                    SseEmitter.event()
                            .name("connected")
                            .reconnectTime(3000L)
                            .data("Conexion SSE establecida")
            );
        }catch (IOException | IllegalStateException e){
            removeEmitter(userId, emitter);
            log.debug("No se pudo establecer la conexión SSE para userId={}", userId);
        }

        return emitter;
    }

    @Override
    public void send(UUID userId, String eventName, Attendance attendance) {
        Set<SseEmitter> userEmitters = emitters.get(userId);

        if (userEmitters == null) {
            return;
        }

        for (SseEmitter emitter: userEmitters){
            try{
                emitter.send(
                    SseEmitter.event().name(eventName).data(attendance)
                );
            }catch (IOException | IllegalStateException exception) {
                removeEmitter(userId, emitter);
                log.debug(
                        "Conexión SSE cerrada durante el envío. userId={}, event={}",
                        userId,
                        eventName
                );
            }catch (Exception exception){
                removeEmitter(userId, emitter);
                log.warn("Error inesperado enviando SSE. userId={}",userId,exception);
            }
        }
    }

    @Override
    public void sendToAll(String eventName, Attendance attendance){

        emitters.forEach(
                (userId, userEmitters) -> {
                    for (SseEmitter emitter : userEmitters) {
                        try {
                            emitter.send(
                                    SseEmitter.event()
                                            .name(eventName)
                                            .data(attendance)
                            );
                        } catch (IOException | IllegalStateException e) {
                            removeEmitter(userId, emitter);

                        }
                    }
                }
        );
    }

    @Scheduled(fixedDelay = 60_000L)
    public void heartbeat() {

        emitters.forEach((userId, userEmitters) -> {
            for (SseEmitter emitter : userEmitters) {
                try {
                    emitter.send(SseEmitter.event().comment("heartbeat"));
                } catch (IOException | IllegalStateException e) {
                    removeEmitter(userId, emitter);
                    log.debug("Conexión SSE inactiva eliminada. userId={}", userId);
                }
            }
        });
    }

    private void addEmitter( UUID userId, SseEmitter emitter) {

        emitters.compute(
                userId,
                (id, userEmitters) -> {

                    if (userEmitters == null) {
                        userEmitters = ConcurrentHashMap.newKeySet();
                    }

                    userEmitters.add(emitter);

                    return userEmitters;
                }
        );
    }


    private void removeEmitter(UUID userId, SseEmitter emitter) {

        emitters.computeIfPresent(
                userId,
                (id, userEmitters) -> {

                    userEmitters.remove(emitter);

                    return userEmitters.isEmpty() ? null : userEmitters;
                }
        );
    }
}