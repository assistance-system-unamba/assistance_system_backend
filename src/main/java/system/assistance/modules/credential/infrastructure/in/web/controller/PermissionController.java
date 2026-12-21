package system.assistance.modules.credential.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.attendance.application.ports.in.person.ListPersonUseCase;
import system.assistance.modules.credential.application.ports.in.permission.*;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.CreatePermissionsRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.permission.UpdatePermissionRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.permission.PermissionsResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/permission")
public class PermissionController {
    private final CreatePermissionUseCase createPermissionUseCase;
    private final CreatePermissionsUseCase createPermissionsUseCase;
    private final ListPermissionUseCase lisPermissionsUseCase;
    private final GetPermissionUseCase getPermissionUseCase;
    private final UpdatePermissionUseCase updatePermissionUseCase;
    private final DeletePermissionUseCase deletePermissionUseCase;


    public PermissionController(
            CreatePermissionUseCase createPermissionUseCase,
            CreatePermissionsUseCase createPermissionsUseCase,
            ListPermissionUseCase lisPermissionsUseCase,
            GetPermissionUseCase getPermissionUseCase,
            UpdatePermissionUseCase updatePermissionUseCase,
            DeletePermissionUseCase deletePermissionUseCase
    ) {
        this.createPermissionUseCase = createPermissionUseCase;
        this.createPermissionsUseCase = createPermissionsUseCase;
        this.lisPermissionsUseCase = lisPermissionsUseCase;
        this.getPermissionUseCase = getPermissionUseCase;
        this.updatePermissionUseCase = updatePermissionUseCase;
        this.deletePermissionUseCase = deletePermissionUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PermissionResponse>> create(
        @Valid @RequestBody CreatePermissionRequest request
    ) {

        PermissionResponse response = createPermissionUseCase.execute(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.ok(
                        HttpStatus.CREATED.value(),
                        "Permiso registrado correctamente",
                        response
                )
        );
    }

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<PermissionsResponse>> createAll(
        @Valid @RequestBody CreatePermissionsRequest request
    ) {

        PermissionsResponse response = createPermissionsUseCase.execute(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.ok(
                    HttpStatus.CREATED.value(),
                    "Permisos registrados correctamente",
                    response
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PermissionResponse>>> findAll() {

        List<PermissionResponse> response = lisPermissionsUseCase.findAll();

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Permisos obtenidos correctamente",
                        response
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PermissionResponse>> findById(
            @PathVariable UUID id
    ) {

        PermissionResponse response = getPermissionUseCase.getById(id);

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Permiso obtenido correctamente",
                        response
                )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<PermissionResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdatePermissionRequest request
    ) {

        PermissionResponse response = updatePermissionUseCase.update(id, request);

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Permiso actualizado correctamente",
                        response
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID id
    ) {

        deletePermissionUseCase.delete(id);

        return ResponseEntity.noContent().build();
    }
}
