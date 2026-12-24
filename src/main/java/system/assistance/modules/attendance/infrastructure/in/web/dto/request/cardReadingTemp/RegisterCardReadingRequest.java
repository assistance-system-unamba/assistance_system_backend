package system.assistance.modules.attendance.infrastructure.in.web.dto.request.cardReadingTemp;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record RegisterCardReadingRequest(
    @NotBlank(message = "El código de la tarjeta es obligatorio")
    @Size(max = 36, message = "El código de la tarjeta no debe superar los 36 caracteres")
    String cardCode,

    @NotBlank(message = "El código del lector es obligatorio")
    @Size(max = 36, message = "El código del lector no debe superar los 36 caracteres")
    String readerCode,

    @NotBlank(message = "El tipo de lectura es obligatorio")
    @Size(max = 45, message = "El tipo de lectura no debe superar los 45 caracteres")
    String type,

    @NotNull(message = "La fecha de lectura es obligatoria")
    LocalDateTime readingDate
) {
}
