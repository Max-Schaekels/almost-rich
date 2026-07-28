package be.maximilien.almostrich.user.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class CreateCustomerRequestValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();

        validator = factory.getValidator();
    }

    @Test
    void shouldAcceptValidRequest() {
        CreateCustomerRequest request = new CreateCustomerRequest("customer@example.com", "Password123");

        Set<ConstraintViolation<CreateCustomerRequest>> violations = validator.validate(request);

        assertThat(violations).isEmpty();
    }

    @Test
    void shouldNotAcceptEmptyEmail() {
        CreateCustomerRequest request = new CreateCustomerRequest("", "Password123");

        Set<ConstraintViolation<CreateCustomerRequest>> violations = validator.validate(request);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("L’adresse e-mail est obligatoire.");
    }

    @Test
    void shouldNotAcceptInvalidEmail() {
        CreateCustomerRequest request = new CreateCustomerRequest("pas-un-email", "Password123");

        Set<ConstraintViolation<CreateCustomerRequest>> violations = validator.validate(request);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("L’adresse e-mail n’est pas valide.");
    }

    @Test
    void shouldNotAcceptEmptyPassword() {
        CreateCustomerRequest request = new CreateCustomerRequest("customer@example.com", "");

        Set<ConstraintViolation<CreateCustomerRequest>> violations = validator.validate(request);

        assertThat(violations).hasSize(2);
    }

    @Test
    void shouldNotAcceptTooShortPassword() {
        CreateCustomerRequest request = new CreateCustomerRequest("customer@example.com", "Pass");

        Set<ConstraintViolation<CreateCustomerRequest>> violations = validator.validate(request);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Le mot de passe doit contenir entre 8 et 72 caractères.");
    }
}