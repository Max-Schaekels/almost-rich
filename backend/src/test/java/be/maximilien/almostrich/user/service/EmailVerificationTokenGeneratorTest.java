package be.maximilien.almostrich.user.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EmailVerificationTokenGeneratorTest {

    private final EmailVerificationTokenGenerator generator = new EmailVerificationTokenGenerator();

    @Test
    void shouldGenerateToken() {
        String token = generator.generate();

        assertThat(token).isNotBlank();
    }

    @Test
    void shouldGenerateUrlSafeTokenWithoutPadding() {
        String token = generator.generate();

        assertThat(token).matches("^[A-Za-z0-9_-]+$");

        assertThat(token).doesNotContain("=");
    }

    @Test
    void shouldGenerateTokenWithExpectedLength() {
        String token = generator.generate();

        assertThat(token).hasSize(43);
    }
}