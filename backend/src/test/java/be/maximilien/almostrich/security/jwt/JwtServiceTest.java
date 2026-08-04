package be.maximilien.almostrich.security.jwt;

import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.user.AlmostRichUserDetails;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class JwtServiceTest {

    private JwtService jwtService;
    private JwtDecoder jwtDecoder;

    @BeforeEach
    void setUp() {
        byte[] secretBytes = new byte[32];
        SecretKey secretKey = new SecretKeySpec(secretBytes, "HmacSHA256");

        JwtEncoder jwtEncoder = NimbusJwtEncoder
                .withSecretKey(secretKey)
                .algorithm(MacAlgorithm.HS256)
                .build();

        jwtDecoder = NimbusJwtDecoder
                .withSecretKey(secretKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();

        JwtProperties jwtProperties = new JwtProperties(
                "unused-in-this-test",
                "https://almostrich.local",
                "almost-rich-web",
                Duration.ofMinutes(10),
                Duration.ofDays(7)
        );

        jwtService = new JwtService(jwtEncoder, jwtProperties);
    }

    @Test
    void shouldGenerateValidAccessToken() {
        AlmostRichUserDetails userDetails = mock(AlmostRichUserDetails.class);

        when(userDetails.getId()).thenReturn(21L);
        when(userDetails.getUsername()).thenReturn("client.test@almostrich.local");

        doReturn(List.of(new SimpleGrantedAuthority("ROLE_CUSTOMER")))
                .when(userDetails)
                .getAuthorities();

        String tokenValue = jwtService.generateAccessToken(userDetails);

        Jwt jwt = jwtDecoder.decode(tokenValue);

        assertThat(tokenValue).isNotBlank();
        assertThat(jwt.getSubject()).isEqualTo("21");
        assertThat(jwt.getIssuer().toString()).isEqualTo("https://almostrich.local");
        assertThat(jwt.getAudience()).containsExactly("almost-rich-web");

        assertThat(jwt.getClaimAsString("email")).isEqualTo("client.test@almostrich.local");

        assertThat(jwt.getClaimAsStringList("roles")).containsExactly("ROLE_CUSTOMER");

        assertThat(jwt.getIssuedAt()).isNotNull();
        assertThat(jwt.getExpiresAt()).isNotNull();

        assertThat(Duration.between(jwt.getIssuedAt(), jwt.getExpiresAt())).isEqualTo(Duration.ofMinutes(10));
    }
}