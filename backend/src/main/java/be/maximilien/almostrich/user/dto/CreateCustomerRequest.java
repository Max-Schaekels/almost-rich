package be.maximilien.almostrich.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCustomerRequest(

        @NotBlank(message = "L’adresse e-mail est obligatoire.")
        @Email(message = "L’adresse e-mail n’est pas valide.")
        String email,

        @NotBlank(message = "Le mot de passe est obligatoire.")
        @Size(
                min = 8,
                max = 72,
                message = "Le mot de passe doit contenir entre 8 et 72 caractères."
        )
        String password
) {
}