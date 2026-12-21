package system.assistance.modules.credential.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.credential.application.ports.in.role.AssignPermissionsUseCase;
import system.assistance.modules.credential.application.ports.in.role.CreateRoleUseCase;
import system.assistance.modules.credential.application.ports.in.role.ListRoleUseCase;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.role.AssignPermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.role.CreateRoleRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.AssignPermissionsResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.role.RoleResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/role")
public class RoleController {
    private final CreateRoleUseCase createRoleUseCase;
    private final ListRoleUseCase listRoleUseCase;
    private final AssignPermissionsUseCase assignPermissionsUseCase;

    public RoleController(
        CreateRoleUseCase createRoleUseCase,
        ListRoleUseCase listRoleUseCase,
        AssignPermissionsUseCase assignPermissionsUseCase
    ) {
        this.createRoleUseCase = createRoleUseCase;
        this.listRoleUseCase = listRoleUseCase;
        this.assignPermissionsUseCase = assignPermissionsUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleResponse>> create(
        @Valid @RequestBody CreateRoleRequest request
    ) {

        RoleResponse response = createRoleUseCase.execute(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(
                HttpStatus.CREATED.value(),
                "Rol registrado correctamente",
                response
            )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleResponse>>> findAll() {

        List<RoleResponse> response = listRoleUseCase.execute();

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Roles obtenidos correctamente",
                response
            )
        );
    }

    @PostMapping("/{roleId}/permissions")
    public ResponseEntity<ApiResponse<AssignPermissionsResponse>> assignPermissions(
        @PathVariable UUID roleId,
        @Valid @RequestBody AssignPermissionsRequest request
    ) {
        AssignPermissionsResponse response = assignPermissionsUseCase.execute(roleId, request);

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Solicitud de asignación de permisos procesada correctamente",
                        response
                )
        );
    }
}
