package system.assistance.modules.credential.application.ports.in.user;

import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateCredentialRequest;

public interface CreateCredentialUseCase {
    boolean execute(CreateCredentialRequest createCredentialRequest);
}
