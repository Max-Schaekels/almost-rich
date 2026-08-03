package be.maximilien.almostrich.exception.security;

public class InvalidAuthenticationException extends RuntimeException {

    public InvalidAuthenticationException() {
        super("Adresse e-mail ou mot de passe incorrect, ou compte indisponible.");
    }
}
