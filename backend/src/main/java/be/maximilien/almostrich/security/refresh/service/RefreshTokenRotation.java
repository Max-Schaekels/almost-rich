package be.maximilien.almostrich.security.refresh.service;

import be.maximilien.almostrich.user.entity.User;

public record RefreshTokenRotation(
        String rawToken,
        User user
) {
}
