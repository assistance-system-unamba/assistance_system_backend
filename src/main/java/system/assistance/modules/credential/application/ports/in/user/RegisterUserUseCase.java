package system.assistance.modules.credential.application.ports.in.user;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.RegisterUserRequest;

public interface RegisterUserUseCase {
    void register(RegisterUserRequest request);
}
