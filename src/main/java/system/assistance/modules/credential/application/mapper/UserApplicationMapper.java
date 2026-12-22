package system.assistance.modules.credential.application.mapper;

import system.assistance.modules.credential.domain.model.User;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.user.UserResponse;

public class UserApplicationMapper {

    public static UserResponse toResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getState(),
                user.getPersonId(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
