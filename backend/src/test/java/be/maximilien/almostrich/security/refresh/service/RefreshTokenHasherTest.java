package be.maximilien.almostrich.security.refresh.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RefreshTokenHasherTest {

    private final RefreshTokenHasher hasher = new RefreshTokenHasher();

    @Test
    void shouldGenerateDeterministicSha256Hash() {
        String firstHash = hasher.hash("refresh-token-test");
        String secondHash = hasher.hash("refresh-token-test");

        assertThat(firstHash).hasSize(64);
        assertThat(firstHash).isEqualTo(secondHash);
    }

    @Test
    void shouldGenerateDifferentHashesForDifferentTokens() {
        String firstHash = hasher.hash("refresh-token-one");
        String secondHash = hasher.hash("refresh-token-two");

        assertThat(firstHash).isNotEqualTo(secondHash);
    }
}