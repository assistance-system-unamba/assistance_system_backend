package system.assistance.modules.attendance.application.ports.in.attendance;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance.RegisterRequest;

public interface RegisterAttendanceUseCase {
    void execute(RegisterRequest request);
}
