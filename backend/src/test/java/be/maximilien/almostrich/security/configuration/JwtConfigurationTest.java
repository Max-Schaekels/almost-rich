package be.maximilien.almostrich.security.configuration;

import org.junit.jupiter.api.Test;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class JwtConfigurationTest {

    @Test
    void shouldConvertRolesClaimToSpringAuthorities() {
        Jwt jwt = Jwt.withTokenValue("test-token")
                .header("alg", "HS256")
                .subject("21")
                .claim("roles", List.of("ROLE_CUSTOMER"))
                .build();

        Converter<Jwt, ? extends AbstractAuthenticationToken> converter = new JwtConfiguration().jwtAuthenticationConverter();

        AbstractAuthenticationToken authentication = converter.convert(jwt);

        assertThat(authentication).isNotNull();

        assertThat(authentication.getAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .contains("ROLE_CUSTOMER");
    }
}