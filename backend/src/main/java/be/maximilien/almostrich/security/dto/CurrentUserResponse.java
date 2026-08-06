package be.maximilien.almostrich.security.dto;

import java.util.List;

public record CurrentUserResponse(Long id, String email, List<String> roles) {
}
