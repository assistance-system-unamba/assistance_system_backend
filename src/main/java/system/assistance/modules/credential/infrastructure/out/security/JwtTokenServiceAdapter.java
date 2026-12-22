package system.assistance.modules.credential.infrastructure.out.security;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;
import system.assistance.modules.credential.application.ports.out.auth.JwtPort;
import system.assistance.modules.credential.domain.model.User;

import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtTokenServiceAdapter implements JwtPort{

    private final JwtProperties jwtProperties;
    private final SecretKey key;

    public JwtTokenServiceAdapter(JwtProperties jwtProperties, SecretKey key) {
        this.jwtProperties = jwtProperties;
        this.key = key;
    }

    @Override
    public String generateAccessToken(User user, UUID sessionId) {

        Instant now = Instant.now();

        Instant expiration = now.plus(this.jwtProperties.accessTokenExpiration());

        return Jwts.builder()
                .issuer(this.jwtProperties.issuer())
                .subject(user.getId().toString())
                .id(UUID.randomUUID().toString())
                .claim("sid", sessionId.toString())
                .claim("email", user.getEmail())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiration))
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    @Override
    public String generateRefreshToken() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    @Override
    public Duration accessTokenExpiration() {
        return jwtProperties.accessTokenExpiration();
    }

    @Override
    public Duration refreshTokenExpiration() {
        return jwtProperties.refreshTokenExpiration();
    }
}
