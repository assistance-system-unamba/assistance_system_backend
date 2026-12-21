package system.assistance.modules.credential.application.services.permission;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import system.assistance.modules.credential.application.mapper.PermissionApplicationMapper;
import system.assistance.modules.credential.application.ports.in.permission.CreatePermissionsUseCase;
import system.assistance.modules.credential.application.ports.out.PermissionRepositoryPort;
import system.assistance.modules.credential.domain.model.Permission;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionsResponse;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CreatePermissionsService implements CreatePermissionsUseCase {

    private final PermissionRepositoryPort permissionRepository;

    public CreatePermissionsService(
        PermissionRepositoryPort permissionRepository
    ) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    @Transactional
    public PermissionsResponse execute(CreatePermissionsRequest request) {
        List<Permission> toRegister = new ArrayList<>();
        List<Map<String, String>> notRegistered = new ArrayList<>();

        Set<String>codes = request.permissions().stream().map(
            item -> item.code().trim()
        ).collect(Collectors.toSet());

        Set<String> existingCodes = new HashSet<>(
                permissionRepository.findExistingCodes(codes)
        );

        for (CreatePermissionRequest item : request.permissions()) {
            String code = item.code().trim();

            if(existingCodes.add(code)){
                Permission permission = PermissionApplicationMapper.toDomain(item);
                permission.setActive(true);
                toRegister.add(permission);
            }else{
                notRegistered.add(Map.of(
                        "code", code,
                        "action", item.action(),
                        "message", "El código ya existe o está duplicado"
                ));
            }
       }

        List<PermissionResponse> saved =permissionRepository.saveAll(toRegister)
                .stream()
                .map(PermissionApplicationMapper::toResponse)
                .toList();

        return new PermissionsResponse(
                saved,
                notRegistered
        );
    }
}
