package system.assistance.modules.attendance.infrastructure.in.web.dto.response;

import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;

import java.time.LocalDateTime;
import java.util.UUID;

public record StudentResponse(
    UUID id,
    String career,
    String faculty,
    StudentState state,
    String email,
    String code,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
