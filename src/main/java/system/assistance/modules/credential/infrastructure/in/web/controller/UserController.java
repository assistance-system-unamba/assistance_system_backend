package system.assistance.modules.credential.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.credential.application.ports.in.user.AssignRoleUseCase;
import system.assistance.modules.credential.application.ports.in.user.CreateUserUseCase;
import system.assistance.modules.credential.application.ports.in.user.GetUserUseCase;
import system.assistance.modules.credential.application.ports.in.user.ListUserUseCase;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.AssignRolRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateCredentialRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateUserRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.AssignRoleResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;
    private final ListUserUseCase listUserUseCase;
    private final AssignRoleUseCase assignRoleUseCase;

    public UserController(
            CreateUserUseCase createUserUseCase,
            GetUserUseCase getUserUseCase,
            ListUserUseCase listUserUseCase,
            AssignRoleUseCase assignRoleUseCase
    ) {
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
        this.listUserUseCase = listUserUseCase;
        this.assignRoleUseCase = assignRoleUseCase;
    }

    @PostMapping("/credential")
    public ResponseEntity<ApiResponse<Void>> createCredential(
        @Valid @RequestBody CreateCredentialRequest request
        //@RequestPart(value = "image", required = false)MultipartFile image
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(
                HttpStatus.CREATED.value(),
                "Usuario registrado exitosamente",
                    null
            )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
        @Valid @RequestBody CreateUserRequest request
    ){
        UserResponse response = createUserUseCase.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.ok(
                        HttpStatus.CREATED.value(),
                        "Usuario registrado exitosamente",
                        response
                )
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponse>> getByUserId(
        @PathVariable UUID userId
    ){
        UserResponse response = getUserUseCase.getById(userId);

        return ResponseEntity.ok(
            ApiResponse.ok(
                    HttpStatus.OK.value(),
                    "Usuario obtenido exitosamente",
                    response
            )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> findAllUser(){
        List<UserResponse> response = listUserUseCase.findAll();

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Lista de usuarios obtenido correctamente",
                response
            )
        );
    }

    @PostMapping("/{userId}/roles")
    public ResponseEntity<ApiResponse<AssignRoleResponse>> assignRoles(
        @PathVariable UUID userId,
        @Valid @RequestBody AssignRolRequest request
    ){
        AssignRoleResponse response = assignRoleUseCase.assign(userId,request);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Solicitud de asignación de roles procesada correctamente",
                response
            )
        );
    }
}
