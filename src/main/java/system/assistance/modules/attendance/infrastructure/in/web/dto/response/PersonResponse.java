package system.assistance.modules.attendance.infrastructure.in.web.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record PersonResponse(
    UUID id,
    String name,
    String lastName,
    String dni,
    String cardCode,
    String imageUrl,
    String gender,
    String phoneNumber,
    String type,
    String occupation,
    UUID studentId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
