package system.assistance.modules.credential.infrastructure.out.security;

import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import system.assistance.modules.credential.application.ports.out.auth.RefreshTokenRepositoryPort;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Component
public class JwtSessionValidator implements OAuth2TokenValidator<Jwt> {

    private final RefreshTokenRepositoryPort refreshTokenRepositoryPort;

    public JwtSessionValidator(
        RefreshTokenRepositoryPort refreshTokenRepositoryPort
    ) {
        this.refreshTokenRepositoryPort = refreshTokenRepositoryPort;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {

        String subject = jwt.getSubject();
        String sid = jwt.getClaimAsString("sid");

        if (subject == null || sid == null) {
            return failure("El access token no contiene una sesión válida");
        }

        UUID userId;
        UUID sessionId;

        try {
            userId = UUID.fromString(subject);
            sessionId = UUID.fromString(sid);
        } catch (IllegalArgumentException ex) {
            return failure("El identificador de sesión no es válido");
        }

        boolean active = refreshTokenRepositoryPort.isSessionActive(
            sessionId,
            userId,
            LocalDateTime.now(ZoneOffset.UTC)
        );

        if (!active) {
            return failure("La sesión ha expirado o ha sido revocada");
        }

        return OAuth2TokenValidatorResult.success();
    }

    private OAuth2TokenValidatorResult failure(String message) {
        return OAuth2TokenValidatorResult.failure(
            new OAuth2Error(
                    "invalid_token",
                    message,
                    null
            )
        );
    }
}
