package system.assistance.modules.credential.application.ports.out;

import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryPort {

    Optional<User> findByEmail(String email);

    Optional<UUID> findUserIdByPersonId(UUID personId);

    Optional<User> findById(UUID userId);

    Optional<User> findByEmailForUpdate(String email);

    AuthUserResult findAuthorizationByUserId(User user);

    boolean existsByEmail(String email);

    boolean existByPersonId(UUID personId);

    boolean existById(UUID userId);

    boolean isActive(UUID userId);

    List<User> findAll();

    User save(User user);
}
