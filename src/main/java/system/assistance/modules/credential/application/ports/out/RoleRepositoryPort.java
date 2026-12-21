package system.assistance.modules.credential.application.ports.out;

import system.assistance.modules.credential.domain.model.Role;

import java.util.List;

public interface RoleRepositoryPort {
    Role save(Role rol);
    boolean existsByName(String name);
    List<Role> findAll();
}
