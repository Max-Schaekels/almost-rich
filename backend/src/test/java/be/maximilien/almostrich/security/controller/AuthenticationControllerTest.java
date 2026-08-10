package be.maximilien.almostrich.security.controller;

import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.configuration.RefreshCookieProperties;
import be.maximilien.almostrich.security.dto.LoginRequest;
import be.maximilien.almostrich.security.dto.LoginResponse;
import be.maximilien.almostrich.security.service.AuthenticationResult;
import be.maximilien.almostrich.security.service.AuthenticationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.Cookie;
import org.springframework.mock.web.MockHttpServletRequest;
import be.maximilien.almostrich.exception.security.InvalidRefreshTokenException;
import be.maximilien.almostrich.security.dto.CurrentUserResponse;
import org.springframework.security.oauth2.jwt.Jwt;
import be.maximilien.almostrich.user.service.EmailVerificationService;
import be.maximilien.almostrich.security.dto.VerifyEmailRequest;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoInteractions;


@ExtendWith(MockitoExtension.class)
class AuthenticationControllerTest {

    @Mock
    private AuthenticationService authenticationService;

    @Mock
    private EmailVerificationService emailVerificationService;

    private AuthenticationController authenticationController;

    @BeforeEach
    void setUp()
    {
        RefreshCookieProperties refreshCookieProperties = new RefreshCookieProperties("almostrich_refresh_token","/api/auth","Strict",false );

        JwtProperties jwtProperties = new JwtProperties("test-secret","https://almostrich.local","almost-rich-web", Duration.ofMinutes(10),Duration.ofDays(7));

        authenticationController = new AuthenticationController( authenticationService, refreshCookieProperties,jwtProperties, emailVerificationService);
    }

    @Test
    void shouldReturnAccessTokenAndRefreshTokenCookie()
    {
        LoginRequest request = new LoginRequest("client.test@gmail.com","Password123!");

        LoginResponse loginResponse = new LoginResponse("access-token","Bearer", 600 );

        AuthenticationResult authenticationResult = new AuthenticationResult( loginResponse,"raw-refresh-token");

        when(authenticationService.login(request)).thenReturn(authenticationResult);

        ResponseEntity<LoginResponse> response = authenticationController.login(request);

        assertThat(response.getStatusCode().value()).isEqualTo(200);

        assertThat(response.getBody()).isSameAs(loginResponse);

        assertThat(response.getHeaders().getFirst(HttpHeaders.SET_COOKIE))
                .contains("almostrich_refresh_token=raw-refresh-token")
                .contains("Path=/api/auth")
                .contains("Max-Age=604800")
                .contains("HttpOnly")
                .contains("SameSite=Strict");
    }

    @Test
    void shouldRefreshTokensFromCookie()
    {
        MockHttpServletRequest request = new MockHttpServletRequest();

        request.setCookies(new Cookie("almostrich_refresh_token","current-refresh-token"));

        LoginResponse loginResponse = new LoginResponse( "new-access-token","Bearer",600);

        AuthenticationResult authenticationResult = new AuthenticationResult( loginResponse,"new-refresh-token");

        when(authenticationService.refresh("current-refresh-token")).thenReturn(authenticationResult);

        ResponseEntity<LoginResponse> response = authenticationController.refresh(request);

        assertThat(response.getStatusCode().value()).isEqualTo(200);

        assertThat(response.getBody()).isSameAs(loginResponse);

        assertThat(response.getHeaders()
                .getFirst(HttpHeaders.SET_COOKIE))
                .contains("almostrich_refresh_token=new-refresh-token")
                .contains("Path=/api/auth")
                .contains("Max-Age=604800")
                .contains("HttpOnly")
                .contains("SameSite=Strict");

        verify(authenticationService).refresh("current-refresh-token");
    }

    @Test
    void shouldRejectRefreshRequestWithoutCookie()
    {
        MockHttpServletRequest request = new MockHttpServletRequest();

        assertThatThrownBy(() -> authenticationController.refresh(request))
                .isInstanceOf(InvalidRefreshTokenException.class)
                .hasMessage("Le jeton de renouvellement est invalide ou a expiré.");

        verifyNoInteractions(authenticationService);
    }

    @Test
    void shouldLogoutAndDeleteRefreshTokenCookie()
    {
        MockHttpServletRequest request = new MockHttpServletRequest();

        request.setCookies(new Cookie("almostrich_refresh_token","current-refresh-token"));

        ResponseEntity<Void> response = authenticationController.logout(request);

        assertThat(response.getStatusCode().value()).isEqualTo(204);

        assertThat(response.getBody()).isNull();

        assertThat(response.getHeaders()
                .getFirst(HttpHeaders.SET_COOKIE))
                .contains("almostrich_refresh_token=")
                .contains("Path=/api/auth")
                .contains("Max-Age=0")
                .contains("HttpOnly")
                .contains("SameSite=Strict");

        verify(authenticationService).logout("current-refresh-token");
    }

    @Test
    void shouldReturnCurrentUserFromJwt()
    {
        Jwt jwt = new Jwt("access-token",Instant.now(),Instant.now().plusSeconds(600),
                Map.of("alg", "HS256"),
                Map.of("sub", "21","email", "client.test@gmail.com","roles", List.of("CUSTOMER") )
        );

        ResponseEntity<CurrentUserResponse> response = authenticationController.me(jwt);

        assertThat(response.getStatusCode().value()).isEqualTo(200);

        assertThat(response.getBody()).isNotNull();

        assertThat(response.getBody().id()).isEqualTo(21L);

        assertThat(response.getBody().email()).isEqualTo("client.test@gmail.com");

        assertThat(response.getBody().roles()).containsExactly("CUSTOMER");
    }

    @Test
    void shouldVerifyEmail() {
        VerifyEmailRequest request = new VerifyEmailRequest("raw-verification-token");

        ResponseEntity<Void> response = authenticationController.verifyEmail(request);

        assertThat(response.getStatusCode().value()).isEqualTo(204);
        assertThat(response.getBody()).isNull();

        verify(emailVerificationService).verify("raw-verification-token");
    }
}