package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.application.ports.out.UserRepositoryPort;
import system.assistance.modules.credential.domain.model.User;
import system.assistance.modules.credential.infrastructure.out.persistence.mapper.UserPersistenceMapper;
import system.assistance.modules.credential.infrastructure.out.persistence.projection.AuthorizationProjection;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.UserJpaRepository;

import java.util.*;

@Repository
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    public UserPersistenceAdapter(
        UserJpaRepository userJpaRepository
    ) {
        this.userJpaRepository = userJpaRepository;
    }


    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(UserPersistenceMapper::toDomain);
    }

    @Override
    public Optional<UUID> findUserIdByPersonId(UUID personId) {
        return userJpaRepository.findUserIdByPersonId(personId);
    }

    @Override
    public Optional<User> findById(UUID userId) {
        return userJpaRepository.findById(userId).map(UserPersistenceMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmailForUpdate(String email) {
        return userJpaRepository.findForUpdateByEmail(email).map(UserPersistenceMapper::toDomain);
    }

    @Override
    public AuthUserResult findAuthorizationByUserId(User user) {
        var authorization = userJpaRepository.findAuthorizationByUserId(user.getId());

        Set<String> roles = new HashSet<>();
        Set<String> permissions = new HashSet<>();

        for (AuthorizationProjection item : authorization) {

            roles.add(item.getRoleName());

            if (Boolean.TRUE.equals(item.getPermissionActive()) && item.getPermissionCode() != null) {
                permissions.add(item.getPermissionCode());
            }
        }
        return new AuthUserResult(
                user.getId(),
                user.getEmail(),
                roles.stream().sorted().toList(),
                permissions.stream().sorted().toList()
        );
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existByPersonId(UUID personId) {
        return userJpaRepository.existsByPersonId(personId);
    }

    @Override
    public boolean existById(UUID userId) {
        return userJpaRepository.existsById(userId);
    }

    @Override
    public boolean isActive(UUID userId) {
        return userJpaRepository.existsByIdAndStateTrue(userId);
    }

    @Override
    public List<User> findAll() {
        return userJpaRepository.findAll(Sort.by("email")).stream().map(UserPersistenceMapper::toDomain).toList();
    }

    @Override
    public User save(User user) {
        return UserPersistenceMapper.toDomain(userJpaRepository.save(UserPersistenceMapper.toEntity(user)));
    }
}
