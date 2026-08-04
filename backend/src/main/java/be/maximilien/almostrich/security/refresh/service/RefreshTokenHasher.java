package be.maximilien.almostrich.security.refresh.service;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
public class RefreshTokenHasher {

    public String hash(String rawToken) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

            byte[] tokenBytes = rawToken.getBytes(StandardCharsets.UTF_8);

            byte[] hashBytes = messageDigest.digest(tokenBytes);

            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("L'algorithme SHA-256 est indisponible.", exception );
        }
    }
}