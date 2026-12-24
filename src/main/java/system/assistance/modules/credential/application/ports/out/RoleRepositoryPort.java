package system.assistance.modules.credential.application.ports.out;

import system.assistance.modules.credential.domain.model.Role;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoleRepositoryPort {
    Role save(Role rol);

    boolean existsByName(String name);

    List<Role> findAll();

    boolean existsById(UUID roleId);

    boolean isActive(UUID roleId);

    Optional<Role> findByName(String rolName);
}
