package system.assistance.modules.credential.infrastructure.out.persistence.adapter;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import system.assistance.modules.credential.application.ports.out.RoleRepositoryPort;
import system.assistance.modules.credential.domain.model.Role;
import system.assistance.modules.credential.infrastructure.out.persistence.entity.RoleEntity;
import system.assistance.modules.credential.infrastructure.out.persistence.mapper.RolePersistenceMapper;
import system.assistance.modules.credential.infrastructure.out.persistence.repository.RoleJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RolePersistenceAdapter implements RoleRepositoryPort {

    private final RoleJpaRepository roleJpaRepository;

    public RolePersistenceAdapter(RoleJpaRepository roleJpaRepository) {
        this.roleJpaRepository = roleJpaRepository;
    }

    @Override
    public Role save(Role rol) {
        RoleEntity entity = RolePersistenceMapper.toEntity(rol);
        RoleEntity saved = roleJpaRepository.save(entity);
        return RolePersistenceMapper.toDomain(saved);
    }

    @Override
    public boolean existsByName(String name) {
        return roleJpaRepository.existsByName(name);
    }

    @Override
    public List<Role> findAll() {
        return roleJpaRepository.findAll(Sort.by("name"))
                .stream()
                .map(RolePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsById(UUID roleId) {
        return roleJpaRepository.existsById(roleId);
    }

    @Override
    public boolean isActive(UUID roleId) {
        return roleJpaRepository.existsByIdAndActiveTrue(roleId);
    }

    @Override
    public Optional<Role> findByName(String rolName) {
        return roleJpaRepository.findByName(rolName).map(RolePersistenceMapper::toDomain);
    }
}

