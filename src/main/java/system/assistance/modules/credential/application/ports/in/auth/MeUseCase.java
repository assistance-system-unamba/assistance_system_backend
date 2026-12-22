package system.assistance.modules.credential.application.ports.in.auth;

import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;

import java.util.UUID;

public interface MeUseCase {
    AuthUserResult me(UUID userId);
}
