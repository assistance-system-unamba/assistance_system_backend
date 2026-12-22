package system.assistance.modules.credential.application.ports.in.user;

import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

import java.util.UUID;

public interface GetUserUseCase {
    UserResponse getById(UUID userId);
}
