package be.maximilien.almostrich.security.controller;

import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.dto.LoginRequest;
import be.maximilien.almostrich.security.dto.LoginResponse;
import be.maximilien.almostrich.security.service.AuthenticationService;
import be.maximilien.almostrich.user.service.EmailVerificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import be.maximilien.almostrich.security.configuration.RefreshCookieProperties;
import be.maximilien.almostrich.security.service.AuthenticationResult;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import be.maximilien.almostrich.exception.security.InvalidRefreshTokenException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import be.maximilien.almostrich.security.dto.CurrentUserResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import java.time.Duration;
import be.maximilien.almostrich.security.dto.VerifyEmailRequest;



@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final RefreshCookieProperties refreshCookieProperties;
    private final JwtProperties jwtProperties;
    private final EmailVerificationService emailVerificationService;

    public AuthenticationController(
            AuthenticationService authenticationService,
            RefreshCookieProperties refreshCookieProperties,
            JwtProperties jwtProperties,
            EmailVerificationService emailVerificationService
    ) {
        this.authenticationService = authenticationService;
        this.refreshCookieProperties = refreshCookieProperties;
        this.jwtProperties = jwtProperties;
        this.emailVerificationService = emailVerificationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request)
    {
        AuthenticationResult result = authenticationService.login(request);

        ResponseCookie refreshCookie = createRefreshCookie(result.refreshToken());

        return ResponseEntity
                .ok()
                .header( HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(result.loginResponse());
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(HttpServletRequest request)
    {
        String rawRefreshToken = extractRefreshToken(request);

        AuthenticationResult result = authenticationService.refresh(rawRefreshToken);

        ResponseCookie refreshCookie = createRefreshCookie(result.refreshToken());

        return ResponseEntity
                .ok()
                .header(HttpHeaders.SET_COOKIE,refreshCookie.toString())
                .body(result.loginResponse());
    }


    private String extractRefreshToken( HttpServletRequest request)
    {
        Cookie[] cookies = request.getCookies();

        if (cookies == null)
        {
            throw new InvalidRefreshTokenException();
        }

        for (Cookie cookie : cookies) {
            if (refreshCookieProperties.name().equals(cookie.getName()))
            {
                return cookie.getValue();
            }
        }

        throw new InvalidRefreshTokenException();
    }

    private ResponseCookie createRefreshCookie( String rawRefreshToken)
    {
        return ResponseCookie
                .from(refreshCookieProperties.name(),rawRefreshToken)
                .httpOnly(true)
                .secure(refreshCookieProperties.secure())
                .sameSite(refreshCookieProperties.sameSite())
                .path(refreshCookieProperties.path())
                .maxAge(jwtProperties.refreshTokenDuration())
                .build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request)
    {
        String rawRefreshToken = extractRefreshToken(request);

        authenticationService.logout(rawRefreshToken);

        ResponseCookie deletedRefreshCookie = createDeletedRefreshCookie();

        return ResponseEntity
                .noContent()
                .header(HttpHeaders.SET_COOKIE,deletedRefreshCookie.toString())
                .build();
    }

    private ResponseCookie createDeletedRefreshCookie()
    {
        return ResponseCookie
                .from(refreshCookieProperties.name(),"")
                .httpOnly(true)
                .secure(refreshCookieProperties.secure())
                .sameSite(refreshCookieProperties.sameSite())
                .path(refreshCookieProperties.path())
                .maxAge(Duration.ZERO)
                .build();
    }

    @GetMapping("/me")
    public ResponseEntity<CurrentUserResponse> me(@AuthenticationPrincipal Jwt jwt)
    {
        CurrentUserResponse response = new CurrentUserResponse(Long.valueOf(jwt.getSubject()),jwt.getClaimAsString("email"),jwt.getClaimAsStringList("roles"));

        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify-email")
    public ResponseEntity<Void> verifyEmail(@Valid @RequestBody VerifyEmailRequest request)
    {
        emailVerificationService.verify(request.token());

        return ResponseEntity.noContent().build();
    }
}
