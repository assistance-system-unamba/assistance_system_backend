package system.assistance.modules.credential.application.services.auth;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.credential.application.ports.in.auth.LogoutUseCase;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenHasherPort;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenRepositoryPort;

@Service
public class LogoutService implements LogoutUseCase{

    private final RefreshTokenHasherPort refreshTokenHasherPort;
    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;

    public LogoutService(
        RefreshTokenHasherPort refreshTokenHasherPort,
        RefreshTokenRepositoryPort refreshTokenRepositoryPort
    ) {
        this.refreshTokenHasherPort = refreshTokenHasherPort;
        this.refreshTokenRepositoryPort = refreshTokenRepositoryPort;
    }

    @Override
    @Transactional
    public void logout(String refreshToken) {
        String tokenHash =refreshTokenHasherPort.hash(refreshToken);

        refreshTokenRepositoryPort.findByTokenHashForUpdate(tokenHash).ifPresent(
            session -> {
                if (Boolean.FALSE.equals(session.getRevoked())) {
                    session.revoke();
                    refreshTokenRepositoryPort.save(session);
                }
            }
        );
    }
}
