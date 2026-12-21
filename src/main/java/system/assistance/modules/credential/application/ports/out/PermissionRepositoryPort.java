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

    boolean existsByCode(String code);

    Set<String> findExistingCodes(Set<String> codes);

    boolean existsByCodeAndIdNot(String code, UUID id);

    void delete(Permission permission);
}
