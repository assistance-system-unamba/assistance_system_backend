package system.assistance.modules.credential.application.services.auth;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.application.ports.in.auth.MeUseCase;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.ResourceNotFoundException;
import system.assistance.modules.credential.domain.exceptions.UserDisabledException;
import system.assistance.modules.credential.domain.model.User;

import java.util.UUID;

@Service
public class MeService implements MeUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public MeService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    @Transactional(readOnly = true)
    public AuthUserResult me(UUID userId) {

        User user = userRepositoryPort.findById(userId).orElseThrow(
            () ->new ResourceNotFoundException("Usuario no encontrado")
        );

        if (!Boolean.TRUE.equals(user.getState())) {
            throw new UserDisabledException("El usuario está desactivado");
        }

        return userRepositoryPort.findAuthorizationByUserId(user);
    }
}
