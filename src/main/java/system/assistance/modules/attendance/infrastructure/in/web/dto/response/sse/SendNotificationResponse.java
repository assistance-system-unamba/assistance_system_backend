package system.assistance.modules.attendance.infrastructure.in.web.dto.response.sse;

import java.time.LocalDateTime;

public record SendNotificationResponse(
        String fullName,
        String dni,
        String imageUrl,
        String gender,
        String phoneNumber,
        String type,
        String career,
        String email,
        String studentCode,
        String cardCode,
        String occupation,
        LocalDateTime dateAttendance,
        String dayAttendance,
        String readerName,
        String readerAddress,
        String typeOfReader
) {
}
