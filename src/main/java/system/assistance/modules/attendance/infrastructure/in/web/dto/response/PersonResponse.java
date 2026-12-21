package system.assistance.modules.attendance.infrastructure.in.web.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PersonResponse(
        UUID id,
        String name,
        String lastName,
        String dni,
        String cardCode,
        String imageUrl,
        String gender,
        String phoneNumber,
        String type,
        String occupation,
        String email,
        Boolean state,
        UUID studentId
) {
}
