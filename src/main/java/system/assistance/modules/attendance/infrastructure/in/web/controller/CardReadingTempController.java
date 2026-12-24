package system.assistance.modules.attendance.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.DeleteCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.FindLatestCardReadingUseCase;
import system.assistance.modules.attendance.application.ports.in.cardReadinTemp.RegisterCardReadingUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.cardReadingTemp.RegisterCardReadingRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.CardReadingTempResponse;
import system.assistance.shared.web.response.ApiResponse;

@Controller
@RequestMapping("/card-reading")
public class CardReadingTempController {
    private final RegisterCardReadingUseCase registerCardReadingUseCase;
    private final FindLatestCardReadingUseCase findLatestCardReadingUseCase;
    private final DeleteCardReadingUseCase deleteCardReadingUseCase;

    public CardReadingTempController(
        RegisterCardReadingUseCase registerCardReadingUseCase,
        FindLatestCardReadingUseCase findLatestCardReadingUseCase,
        DeleteCardReadingUseCase deleteCardReadingUseCase
    ) {
        this.registerCardReadingUseCase = registerCardReadingUseCase;
        this.findLatestCardReadingUseCase = findLatestCardReadingUseCase;
        this.deleteCardReadingUseCase = deleteCardReadingUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> register(
        @Valid @RequestBody RegisterCardReadingRequest request
    ) {
        registerCardReadingUseCase.register(request);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Lectura registrada correctamente",
                null
            )
        );
    }

    @GetMapping("/latest/{readerCode}")
    public ResponseEntity<ApiResponse<CardReadingTempResponse>> findLatest(
        @PathVariable String readerCode
    ) {
        CardReadingTempResponse response = findLatestCardReadingUseCase.execute(readerCode);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Lectura obtenida correctamente",
                response
            )
        );
    }

    @DeleteMapping("/{cardCode}")
    public ResponseEntity<ApiResponse<Void>> delete(
        @PathVariable String cardCode
    ) {
        deleteCardReadingUseCase.execute(cardCode);

        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Lectura eliminada correctamente",
                null
            )
        );
    }
}
