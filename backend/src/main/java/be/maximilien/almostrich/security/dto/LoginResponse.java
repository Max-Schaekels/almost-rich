package be.maximilien.almostrich.security.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {
}
