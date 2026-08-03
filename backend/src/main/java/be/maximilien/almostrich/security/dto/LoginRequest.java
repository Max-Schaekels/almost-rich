package be.maximilien.almostrich.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "L'adresse e-mail est obligatoire.")
        @Email(message = "L'adresse e-mail doit être valide")
        String email,

        @NotBlank(message = "Le mot de passe est obligatoire.")
        String password
        ) { }
