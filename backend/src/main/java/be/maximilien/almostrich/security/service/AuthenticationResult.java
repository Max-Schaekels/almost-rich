package be.maximilien.almostrich.security.service;

import be.maximilien.almostrich.security.dto.LoginResponse;

public record AuthenticationResult(
        LoginResponse loginResponse,
        String refreshToken
) {
}
