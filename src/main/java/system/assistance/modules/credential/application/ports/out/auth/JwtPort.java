package system.assistance.modules.credential.application.ports.out.auth;

import system.assistance.modules.credential.domain.model.User;

import java.time.Duration;
import java.util.UUID;


public interface JwtPort {

    String generateAccessToken(User user, UUID sessionId);
    String generateRefreshToken();

    Duration accessTokenExpiration();

    Duration refreshTokenExpiration();
}
