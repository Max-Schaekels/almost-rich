package be.maximilien.almostrich.exception.user;

public class RoleNotFoundException extends RuntimeException {

    public RoleNotFoundException(String roleCode) {
        super("Le rôle demandé est introuvable : " + roleCode);
    }
}