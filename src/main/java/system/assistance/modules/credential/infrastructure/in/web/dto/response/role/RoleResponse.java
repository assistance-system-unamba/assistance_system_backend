package system.assistance.modules.credential.infrastructure.in.web.dto.response.role;

import java.time.LocalDateTime;
import java.util.UUID;

public record RoleResponse(
    UUID id,
    String name,
    String description,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
