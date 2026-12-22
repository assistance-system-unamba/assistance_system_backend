package system.assistance.modules.credential.application.services.auth;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;
import system.assistance.modules.credential.application.ports.in.auth.RefreshTokenUseCase;
import system.assistance.modules.credential.application.ports.out.auth.JwtPort;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenHasherPort;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenRepositoryPort;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.InvalidRefreshTokenException;
import system.assistance.modules.credential.domain.model.RefreshToken;
import system.assistance.modules.credential.domain.model.User;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class RefreshTokenService implements RefreshTokenUseCase{

    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final RefreshTokenHasherPort refreshTokenHasherPort;
    private final UserRepositoryPort userRepositoryPort;
    private final JwtPort jwtPort;

    public RefreshTokenService(
            RefreshTokenRepositoryPort refreshTokenRepositoryPort,
            RefreshTokenHasherPort refreshTokenHasherPort,
            UserRepositoryPort userRepositoryPort,
            JwtPort jwtPort
    ) {
        this.refreshTokenRepositoryPort = refreshTokenRepositoryPort;
        this.refreshTokenHasherPort = refreshTokenHasherPort;
        this.userRepositoryPort = userRepositoryPort;
        this.jwtPort = jwtPort;
    }

    @Override
    @Transactional
    public LoginResult refresh(String refreshToken) {
        String tokenHash =refreshTokenHasherPort.hash(refreshToken);

        RefreshToken session = refreshTokenRepositoryPort
                .findByTokenHashForUpdate(tokenHash)
                .orElseThrow(() -> new InvalidRefreshTokenException(
                        "El refresh token proporcionado no es válido"
                ));

        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC);

        if (!session.isUsableAt(now)) {
            throw new InvalidRefreshTokenException("La sesión ha expirado o ha sido revocada. Inicie sesión nuevamente");
        }

        User user = userRepositoryPort
                .findById(session.getUserId())
                .filter(u -> Boolean.TRUE.equals(u.getState()))
                .orElseThrow(() -> new InvalidRefreshTokenException("La sesión del usuario ya no está disponible"));

        AuthUserResult authUser = userRepositoryPort.findAuthorizationByUserId(user);
        String newAccessToken = jwtPort.generateAccessToken(user, session.getId());
        String newRefreshToken = jwtPort.generateRefreshToken();
        String newRefreshTokenHash =refreshTokenHasherPort.hash(newRefreshToken);
        session.rotate(newRefreshTokenHash);

        refreshTokenRepositoryPort.save(session);

        return new LoginResult(
                newAccessToken,
                newRefreshToken,
                "Bearer",
                jwtPort.accessTokenExpiration().toSeconds(),
                authUser
        );
    }
}
