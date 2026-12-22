package system.assistance.modules.credential.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.credential.application.dto.comand.user.LoginCommand;
import system.assistance.modules.credential.application.dto.result.user.AuthUserResult;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;
import system.assistance.modules.credential.application.ports.in.auth.LoginUseCase;
import system.assistance.modules.credential.application.ports.in.auth.LogoutUseCase;
import system.assistance.modules.credential.application.ports.in.auth.MeUseCase;
import system.assistance.modules.credential.application.ports.in.auth.RefreshTokenUseCase;
import system.assistance.modules.credential.infrastructure.in.web.dto.mapper.LoginWebMapper;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.login.LoginRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.login.RefreshTokenRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.login.LoginResponse;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.login.MeResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final LoginUseCase loginUseCase;
    private final RefreshTokenUseCase refreshUseCase;
    private final LogoutUseCase logoutUseCase;
    private final MeUseCase meUseCase;

    public AuthController(
        LoginUseCase loginUseCase,
        RefreshTokenUseCase refreshUseCase,
        LogoutUseCase logoutUseCase,
        MeUseCase meUseCase
    ) {
        this.loginUseCase = loginUseCase;
        this.refreshUseCase = refreshUseCase;
        this.logoutUseCase = logoutUseCase;
        this.meUseCase = meUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {

        LoginCommand command = LoginWebMapper.toCommand(request);
        LoginResult result = loginUseCase.login(command);
        LoginResponse response = LoginWebMapper.toResponse(result);

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Inicio de sesión exitoso",
                        response
                )
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<LoginResponse>> refresh(
        @Valid @RequestBody RefreshTokenRequest request
    ) {

        LoginResult result = refreshUseCase.refresh(request.refreshToken());
        LoginResponse response =LoginWebMapper.toResponse(result);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(
            ApiResponse.ok(
                    HttpStatus.OK.value(),
                    "Tokens renovados correctamente",
                    response
            )
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
        @Valid @RequestBody RefreshTokenRequest request
    ) {

        logoutUseCase.logout(request.refreshToken());

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<MeResponse>> me(
            @AuthenticationPrincipal Jwt jwt
    ) {

        UUID userId = UUID.fromString(jwt.getSubject());
        AuthUserResult result = meUseCase.me(userId);
        MeResponse response = LoginWebMapper.toMeResponse(result);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(
            ApiResponse.ok(
                    HttpStatus.OK.value(),
                    "Usuario autenticado",
                    response
            )
        );
    }

}
