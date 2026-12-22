package system.assistance.modules.credential.application.ports.in.user;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateUserRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

public interface CreateUserUseCase {
    UserResponse create(CreateUserRequest request);
}
