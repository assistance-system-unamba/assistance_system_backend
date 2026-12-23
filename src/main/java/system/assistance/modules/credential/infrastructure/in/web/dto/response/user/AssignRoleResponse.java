package system.assistance.modules.credential.infrastructure.in.web.dto.response.user;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record AssignRoleResponse(
    UUID userId,
    List<UUID> assigned,
    List<Map<String, String>> notAssigned
) {}
