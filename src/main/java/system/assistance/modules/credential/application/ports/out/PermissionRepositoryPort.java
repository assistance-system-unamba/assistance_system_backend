package system.assistance.modules.credential.application.ports.out;

import system.assistance.modules.credential.domain.model.Permission;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface PermissionRepositoryPort {
    Permission save(Permission permission);

    List<Permission> saveAll(List<Permission> permissions);

    Optional<Permission> findById(UUID id);

    List<Permission> findAll();

    Set<String> findExistingCodes(Set<String> codes);

    void delete(Permission permission);

    boolean existsByCode(String code);

    boolean existsByPermissionId(UUID permissionId);

    boolean isActive(UUID id);
}
