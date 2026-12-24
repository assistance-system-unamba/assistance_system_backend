package system.assistance.modules.attendance.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.in.notification.*;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification.CreateNotificationRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.notification.SendNotificationRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.NotificationResponse;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.notification.AssignNotificationResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final SubscribeNotificationUseCase subscribeNotificationUseCase;
    private final CreateNotificationUseCase createNotificationUseCase;
    private final GetNotificationUseCase getNotificationUseCase;
    private final ListNotificationUseCase listNotificationUseCase;
    private final SendNotificationUseCase sendNotificationUseCase;

    public NotificationController(
            SubscribeNotificationUseCase subscribeNotificationUseCase,
            CreateNotificationUseCase createNotificationUseCase,
            GetNotificationUseCase getNotificationUseCase,
            ListNotificationUseCase listNotificationUseCase,
            SendNotificationUseCase sendNotificationUseCase
    ) {
        this.subscribeNotificationUseCase = subscribeNotificationUseCase;
        this.createNotificationUseCase = createNotificationUseCase;
        this.getNotificationUseCase = getNotificationUseCase;
        this.listNotificationUseCase = listNotificationUseCase;
        this.sendNotificationUseCase = sendNotificationUseCase;
    }

    @GetMapping(value =  "/subscribe", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribe(@AuthenticationPrincipal Jwt jwt) {
        UUID userId = UUID.fromString(jwt.getSubject());
        return  subscribeNotificationUseCase.execute(userId);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NotificationResponse>> create(
        @Valid @RequestBody CreateNotificationRequest request
    ) {
        NotificationResponse response = createNotificationUseCase.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(
                HttpStatus.CREATED.value(),
                "Notificación registrada exitosamente",
                response
            )
        );
    }

    @GetMapping("/{notificationId}")
    public ResponseEntity<ApiResponse<NotificationResponse>> getById(
        @PathVariable UUID notificationId
    ) {
        NotificationResponse response = getNotificationUseCase.getById(notificationId);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Notificación obtenida exitosamente",
                response
            )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> findAll(
        @RequestParam(required = false) Boolean read
    ) {
        List<NotificationResponse> response = listNotificationUseCase.findAll(read);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Lista de notificaciones obtenida correctamente",
                response
            )
        );
    }

    @PostMapping("/{notificationId}/send")
    public ResponseEntity<ApiResponse<AssignNotificationResponse>> sendToUsers(
        @PathVariable UUID notificationId,
        @Valid @RequestBody SendNotificationRequest request
    ){
        AssignNotificationResponse response = sendNotificationUseCase.send(notificationId, request);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Solicitud de envio de notificaciones procesada correctamente",
                response
            )
        );
    }
}
