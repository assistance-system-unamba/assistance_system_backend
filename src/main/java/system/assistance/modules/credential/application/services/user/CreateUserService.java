package system.assistance.modules.credential.application.services.user;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.ports.in.user.CreateUserUseCase;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateCredentialRequest;

@Service
public class CreateUserService implements CreateUserUseCase {
    @Override
    @Transactional
    public void execute(CreateCredentialRequest createCredentialRequest) {

    }
}
