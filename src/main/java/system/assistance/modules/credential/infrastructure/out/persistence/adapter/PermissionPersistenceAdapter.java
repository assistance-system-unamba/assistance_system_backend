package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.PermissionEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.mapper.PermissionPersistenceMapper;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.PermissionJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public class PermissionPersistenceAdapter implements PermissionRepositoryPort {

    private final PermissionJpaRepository permissionJpaRepository;

    public PermissionPersistenceAdapter(
            PermissionJpaRepository permissionJpaRepository
    ) {
        this.permissionJpaRepository = permissionJpaRepository;
    }

    @Override
    public Permission save(Permission permission) {
        PermissionEntity entity = PermissionPersistenceMapper.toEntity(permission);
        PermissionEntity saved = permissionJpaRepository.save(entity);
        return PermissionPersistenceMapper.toDomain(saved);
    }

    @Override
    public List<Permission> saveAll(List<Permission> permissions) {
        List<PermissionEntity> entities = permissions.stream().map(PermissionPersistenceMapper::toEntity).toList();
        return permissionJpaRepository.saveAllAndFlush(entities)
                .stream()
                .map(PermissionPersistenceMapper::toDomain)
                .toList();
    }


    @Override
    public Optional<Permission> findById(UUID id) {
        return permissionJpaRepository.findById(id).map(PermissionPersistenceMapper::toDomain);
    }

    @Override
    public List<Permission> findAll() {
        return permissionJpaRepository.findAll(Sort.by("module","code")).stream().map(PermissionPersistenceMapper::toDomain).toList();
    }

    @Override
    public boolean existsByCode(String code) {
        return permissionJpaRepository.existsByCode(code);
    }

    @Override
    public boolean existsByPermissionId(UUID permissionId) {
        return permissionJpaRepository.existsById(permissionId);
    }

    @Override
    public Set<String> findExistingCodes(Set<String> codes) {
        return permissionJpaRepository.findExistingCodes(codes);
    }

    @Override
    public boolean isActive(UUID id) {
        return permissionJpaRepository.existsByIdAndActiveTrue(id);
    }

    @Override
    public void delete(Permission permission) {
        permissionJpaRepository.deleteById(permission.getId());
    }
}
