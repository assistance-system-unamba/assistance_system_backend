package system.assistance.modules.credential.application.ports.in.user;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateCredentialRequest;

public interface CreateUserUseCase {
    void execute(CreateCredentialRequest createCredentialRequest);
}
