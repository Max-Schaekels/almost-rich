package be.maximilien.almostrich.exception.user;

public class InvalidEmailVerificationTokenException extends RuntimeException {

    public InvalidEmailVerificationTokenException() {
        super("Le lien de vérification est invalide ou a expiré.");
    }
}