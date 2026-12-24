package system.assistance.modules.attendance.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import system.assistance.modules.attendance.application.ports.in.attendance.RegisterAttendanceUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance.RegisterRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.sse.SendNotificationResponse;
import system.assistance.shared.web.response.ApiResponse;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final RegisterAttendanceUseCase registerAttendanceUseCase;

    public AttendanceController(RegisterAttendanceUseCase registerAttendanceUseCase) {
        this.registerAttendanceUseCase = registerAttendanceUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SendNotificationResponse>> registerAttendance(
        @Valid @RequestBody RegisterRequest request
    ){
        registerAttendanceUseCase.execute(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(
                HttpStatus.CREATED.value(),
                "Asistencia registrada correctamente",
                null
            )
        );
    }
}
