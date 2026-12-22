package system.assistance.modules.credential.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.user.CreateCredentialRequest;
import system.assistance.shared.web.response.ApiResponse;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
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
}
