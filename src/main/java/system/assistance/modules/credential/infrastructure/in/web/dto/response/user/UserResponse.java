package system.assistance.modules.credential.infrastructure.in.web.dto.response.user;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(
    UUID id,
    String email,
    Boolean state,
    UUID personId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
