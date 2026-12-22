package system.assistance.modules.credential.application.services.auth;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.dto.comand.user.LoginCommand;
import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;
import system.assistance.modules.credential.application.ports.in.auth.LoginUseCase;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.application.ports.out.auth.JwtPort;
import system.assistance.modules.credential.application.ports.out.auth.PasswordHasherPort;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenHasherPort;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenRepositoryPort;
import system.assistance.modules.credential.domain.exceptions.InvalidCredentialsException;
import system.assistance.modules.credential.domain.exceptions.UserDisabledException;
import system.assistance.modules.credential.domain.model.RefreshToken;
import system.assistance.modules.credential.domain.model.User;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Locale;
import java.util.UUID;


@Service
public class AuthenticateUserService implements LoginUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordHasherPort passwordHasherPort;
    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;
    private final RefreshTokenHasherPort refreshTokenHasherPort;
    private final JwtPort jwtPort;

    public AuthenticateUserService(
            UserRepositoryPort userRepositoryPort,
            PasswordHasherPort passwordHasherPort,
            RefreshTokenRepositoryPort refreshTokenRepositoryPort,
            RefreshTokenHasherPort refreshTokenHasherPort,
            JwtPort jwtPort
    ) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordHasherPort = passwordHasherPort;
        this.refreshTokenRepositoryPort = refreshTokenRepositoryPort;
        this.refreshTokenHasherPort = refreshTokenHasherPort;
        this.jwtPort = jwtPort;
    }

    @Override
    @Transactional
    public LoginResult login(LoginCommand command) {

        String email = command.email().trim().toLowerCase(Locale.ROOT);

        User user = userRepositoryPort.findByEmail(email).orElseThrow(
            () -> new InvalidCredentialsException("Credenciales inválidas")
        );

        if (!Boolean.TRUE.equals(user.getState())) {
            throw new UserDisabledException("El usuario esta desactivado");
        }

        if(!passwordHasherPort.matches(command.password(), user.getPassword())){
            throw new InvalidCredentialsException("Credenciales invalidas");
        }

        AuthUserResult authUser = userRepositoryPort.findAuthorizationByUserId(user);
        String refreshToken = jwtPort.generateRefreshToken();
        String refreshTokenHash = refreshTokenHasherPort.hash(refreshToken);
        LocalDateTime expiresAt = LocalDateTime.now(ZoneOffset.UTC).plus(jwtPort.refreshTokenExpiration());

        RefreshToken session = refreshTokenRepositoryPort.findByUserId(user.getId()).orElseGet(() -> new RefreshToken(
            UUID.randomUUID(),
            user.getId(),
            refreshTokenHash,
            expiresAt,
            false,
            null
        ));

        session.setTokenHash(refreshTokenHash);
        session.setExpiresAt(expiresAt);
        session.setRevoked(false);

        refreshTokenRepositoryPort.save(session);
        String accessToken = jwtPort.generateAccessToken(user, session.getId());

        refreshTokenRepositoryPort.save(session);

        return new LoginResult(
            accessToken,
            refreshToken,
            "Bearer",
            jwtPort.accessTokenExpiration().toSeconds(),
            authUser
        );
    }
}
