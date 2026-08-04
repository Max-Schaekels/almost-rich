package be.maximilien.almostrich.security.refresh.service;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;

@Component
public class RefreshTokenGenerator {

    private static final int TOKEN_SIZE_BYTES = 32;

    private final SecureRandom secureRandom;

    public RefreshTokenGenerator() {
        this.secureRandom = new SecureRandom();
    }

    public String generate() {
        byte[] tokenBytes = new byte[TOKEN_SIZE_BYTES];

        secureRandom.nextBytes(tokenBytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(tokenBytes);
    }
}