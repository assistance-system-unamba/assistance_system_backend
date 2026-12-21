package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.stereotype.Repository;
import system.assistance.modules.credential.application.ports.out.user.RefreshTokenRepositoryPort;
import system.assistance.modules.credential.domain.model.RefreshToken;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RefreshTokenEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.exceptions.DataPersistenceException;
import system.assistance.modules.credential.infrastructure.out.persistence.mapper.RefreshTokenPersistenceMapper;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.RefreshTokenJpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RefreshTokenPersistenceAdapter implements RefreshTokenRepositoryPort {

    private final RefreshTokenJpaRepository refreshTokenJpaRepository;
    private final RefreshTokenPersistenceMapper refreshTokenMapper;

    public RefreshTokenPersistenceAdapter(
        RefreshTokenJpaRepository refreshTokenJpaRepository,
        RefreshTokenPersistenceMapper refreshTokenMapper
    ) {
        this.refreshTokenJpaRepository = refreshTokenJpaRepository;
        this.refreshTokenMapper = refreshTokenMapper;
    }

    @Override
    public RefreshToken save(RefreshToken refreshToken) {
        RefreshTokenEntity entity = refreshTokenMapper.toEntity(refreshToken);
        try{
            RefreshTokenEntity saved = refreshTokenJpaRepository.save(entity);
            return refreshTokenMapper.toDomain(saved);
        }catch (IllegalArgumentException ix){
            throw new DataPersistenceException("Error al guardar el dato, no puede ser nulo");
        }catch(OptimisticLockingFailureException oe){
            throw new DataPersistenceException("Los campos son diferentes o la entidad no existe");
        }catch(TransientDataAccessException ex){
            throw new DataPersistenceException("Error al guardar en la base de datos", ex);
        }
    }

    @Override
    public Optional<RefreshToken> findByUserId(UUID userId) {
        return refreshTokenJpaRepository
                .findByUserId(userId)
                .map(refreshTokenMapper::toDomain);

    }

    @Override
    public Optional<RefreshToken> findByTokenHashForUpdate(String tokenHash) {
        return refreshTokenJpaRepository.findByTokenHash(tokenHash).map(refreshTokenMapper::toDomain);
    }

    @Override
    public boolean isSessionActive(UUID sessionId, UUID userId, LocalDateTime now) {
        return refreshTokenJpaRepository.existsByIdAndUserIdAndRevokedFalseAndExpiresAtAfter(
            sessionId,
            userId,
            now
        );
    }
}
