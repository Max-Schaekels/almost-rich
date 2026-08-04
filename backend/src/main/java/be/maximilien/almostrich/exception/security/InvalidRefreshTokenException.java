package be.maximilien.almostrich.exception.security;

public class InvalidRefreshTokenException extends RuntimeException {

    public InvalidRefreshTokenException() {
        super("Le jeton de renouvellement est invalide ou a expiré.");
    }
}