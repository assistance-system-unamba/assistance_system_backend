package system.assistance.modules.attendance.application.ports.in.cardReadinTemp;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.cardReadingTemp.RegisterCardReadingRequest;

public interface RegisterCardReadingUseCase {
    void register(RegisterCardReadingRequest request);
}
