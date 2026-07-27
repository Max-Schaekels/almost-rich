package be.maximilien.almostrich.exception;

public class RoleNotFoundException extends RuntimeException {

    public RoleNotFoundException(String roleCode) {
        super("Le rôle demandé est introuvable : " + roleCode);
    }
}