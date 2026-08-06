package be.maximilien.almostrich.security.service;

import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.dto.LoginResponse;
import be.maximilien.almostrich.security.jwt.JwtService;
import be.maximilien.almostrich.security.refresh.service.RefreshTokenRotation;
import be.maximilien.almostrich.security.refresh.service.RefreshTokenService;
import be.maximilien.almostrich.security.user.AlmostRichUserDetails;
import be.maximilien.almostrich.security.user.AlmostRichUserDetailsService;
import be.maximilien.almostrich.user.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @Mock
    private RefreshTokenService refreshTokenService;

    @Mock
    private AlmostRichUserDetailsService userDetailsService;

    private AuthenticationService authenticationService;

    @BeforeEach
    void setUp() {
        JwtProperties jwtProperties = new JwtProperties(
                "test-secret",
                "https://almostrich.local",
                "almost-rich-web",
                Duration.ofMinutes(10),
                Duration.ofDays(7)
        );

        authenticationService = new AuthenticationService(authenticationManager, jwtService, jwtProperties, refreshTokenService, userDetailsService);
    }

    @Test
    void shouldRefreshAccessAndRefreshTokens() {
        User user = new User("client.test@gmail.com","$2a$10$hashedPassword");
        user.activate();

        RefreshTokenRotation rotation = new RefreshTokenRotation("new-refresh-token",user);

        AlmostRichUserDetails userDetails = new AlmostRichUserDetails(user, List.of( new SimpleGrantedAuthority("CUSTOMER")));

        when(refreshTokenService.rotate("current-refresh-token")).thenReturn(rotation);

        when(userDetailsService.loadUserByUsername( "client.test@gmail.com")).thenReturn(userDetails);

        when(jwtService.generateAccessToken(userDetails)).thenReturn("new-access-token");

        AuthenticationResult result = authenticationService.refresh("current-refresh-token" );

        LoginResponse response = result.loginResponse();

        assertThat(response.accessToken()).isEqualTo("new-access-token");

        assertThat(response.tokenType()).isEqualTo("Bearer");

        assertThat(response.expiresIn()).isEqualTo(600);

        assertThat(result.refreshToken()).isEqualTo("new-refresh-token");

        verify(refreshTokenService).rotate("current-refresh-token");

        verify(userDetailsService).loadUserByUsername("client.test@gmail.com");

        verify(jwtService).generateAccessToken(userDetails);
    }
}
