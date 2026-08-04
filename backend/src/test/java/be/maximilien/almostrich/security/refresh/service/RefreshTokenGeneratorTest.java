package be.maximilien.almostrich.security.refresh.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RefreshTokenGeneratorTest {

    private final RefreshTokenGenerator generator = new RefreshTokenGenerator();

    @Test
    void shouldGenerateUrlSafeTokenWithExpectedLength() {
        String token = generator.generate();

        assertThat(token).hasSize(43);
        assertThat(token).matches("[A-Za-z0-9_-]+");
    }

    @Test
    void shouldGenerateDifferentTokens() {
        String firstToken = generator.generate();
        String secondToken = generator.generate();

        assertThat(firstToken).isNotEqualTo(secondToken);
    }
}