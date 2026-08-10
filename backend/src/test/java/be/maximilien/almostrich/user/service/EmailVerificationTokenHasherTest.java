package be.maximilien.almostrich.user.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EmailVerificationTokenHasherTest {

    private final EmailVerificationTokenHasher hasher = new EmailVerificationTokenHasher();

    @Test
    void shouldHashToken() {
        String hash = hasher.hash("test-token");

        assertThat(hash).isNotBlank();
        assertThat(hash).hasSize(64);
    }

    @Test
    void shouldAlwaysProduceSameHashForSameToken() {
        String firstHash = hasher.hash("same-token");
        String secondHash = hasher.hash("same-token");

        assertThat(firstHash).isEqualTo(secondHash);
    }

    @Test
    void shouldProduceDifferentHashesForDifferentTokens() {
        String firstHash = hasher.hash("token-one");
        String secondHash = hasher.hash("token-two");

        assertThat(firstHash).isNotEqualTo(secondHash);
    }

    @Test
    void shouldProduceLowercaseHexadecimalHash() {
        String hash = hasher.hash("test-token");

        assertThat(hash).matches("^[0-9a-f]{64}$");
    }
}