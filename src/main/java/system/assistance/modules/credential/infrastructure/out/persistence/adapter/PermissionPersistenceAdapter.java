package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import jakarta.persistence.EntityManager;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.PermissionEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.mapper.PermissionPersistenceMapper;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.PermissionJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Component
public class PermissionPersistenceAdapter implements PermissionRepositoryPort {

    private final PermissionJpaRepository permissionJpaRepository;
    private final EntityManager entityManager;

    public PermissionPersistenceAdapter(
            PermissionJpaRepository permissionJpaRepository,
            EntityManager entityManager
    ) {
        this.permissionJpaRepository = permissionJpaRepository;
        this.entityManager = entityManager;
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
    public Set<String> findExistingCodes(Set<String> codes) {
        return permissionJpaRepository.findExistingCodes(codes);
    }

    @Override
    public boolean existsByCodeAndIdNot(String code, UUID id) {
        return permissionJpaRepository.existsByCodeAndIdNot(code, id);
    }

    @Override
    public void delete(Permission permission) {
        permissionJpaRepository.deleteById(permission.getId());
    }
}
