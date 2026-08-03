package be.maximilien.almostrich.exception.user;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException() {
        super("Cette adresse e-mail est déjà utilisée.");
    }
}
