package system.assistance.modules.credential.infrastructure.in.web.dto.response.role;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record AssignPermissionsResponse(
        UUID roleId,
        List<UUID> assigned,
        List<Map<String, String>> notAssigned
) {
}
