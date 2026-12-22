package system.assistance.modules.credential.application.ports.out.auth;

import system.assistance.modules.credential.domain.model.RefreshToken;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepositoryPort {
    RefreshToken save(RefreshToken refreshToken);
    Optional<RefreshToken> findByUserId(UUID userId);
    Optional<RefreshToken> findByTokenHashForUpdate(String tokenHash);
    boolean isSessionActive(UUID sessionId, UUID userId, LocalDateTime now);
}
