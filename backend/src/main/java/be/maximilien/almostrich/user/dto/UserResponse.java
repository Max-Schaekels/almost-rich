package be.maximilien.almostrich.user.dto;

import be.maximilien.almostrich.user.entity.UserStatus;
import be.maximilien.almostrich.user.entity.User;

import java.time.OffsetDateTime;

public record UserResponse(Long id, String email, UserStatus status, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getStatus(), user.getCreatedAt(), user.getUpdatedAt());
    }
}
