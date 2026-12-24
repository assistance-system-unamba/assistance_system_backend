package system.assistance.modules.attendance.application.ports.in.person;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;

import java.util.UUID;

public interface AssignCardUseCase {
    PersonResponse assign(UUID personId, String readerCode);
}
