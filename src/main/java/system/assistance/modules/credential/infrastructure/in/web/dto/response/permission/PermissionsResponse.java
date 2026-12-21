package system.assistance.modules.credential.infrastructure.in.web.dto.response.permission;

import java.util.List;
import java.util.Map;

public record PermissionsResponse(
    List<PermissionResponse> registered,
    List<Map<String, String>> notRegistered
) {}
