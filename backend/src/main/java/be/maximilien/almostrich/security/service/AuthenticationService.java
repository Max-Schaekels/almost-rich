package be.maximilien.almostrich.security.service;


import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.dto.LoginRequest;
import be.maximilien.almostrich.security.dto.LoginResponse;
import be.maximilien.almostrich.security.jwt.JwtService;
import be.maximilien.almostrich.security.user.AlmostRichUserDetails;
import be.maximilien.almostrich.security.user.AlmostRichUserDetailsService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import be.maximilien.almostrich.exception.security.InvalidAuthenticationException;
import org.springframework.security.core.AuthenticationException;
import be.maximilien.almostrich.security.refresh.service.RefreshTokenService;
import be.maximilien.almostrich.security.refresh.service.RefreshTokenRotation;


@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final RefreshTokenService refreshTokenService;
    private final AlmostRichUserDetailsService userDetailsService;

    public AuthenticationService(AuthenticationManager authenticationManager, JwtService jwtService, JwtProperties jwtProperties, RefreshTokenService refreshTokenService, AlmostRichUserDetailsService userDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.jwtProperties = jwtProperties;
        this.refreshTokenService = refreshTokenService;
        this.userDetailsService = userDetailsService;
    }

    public AuthenticationResult login(LoginRequest request) {
        Authentication authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(request.email(), request.password());

        Authentication authenticationResult;

        try
        {
            authenticationResult = authenticationManager.authenticate(authenticationRequest);
        }
        catch (AuthenticationException exception)
        {
            throw new InvalidAuthenticationException();
        }

        AlmostRichUserDetails userDetails = (AlmostRichUserDetails) authenticationResult.getPrincipal();

        String accessToken = jwtService.generateAccessToken(userDetails);

        String refreshToken = refreshTokenService.create(userDetails.getUser());

        LoginResponse loginResponse = new LoginResponse(accessToken,"Bearer", jwtProperties.accessTokenDuration().toSeconds());

        return new AuthenticationResult( loginResponse, refreshToken);
    }

    public AuthenticationResult refresh(String rawRefreshToken) {
        RefreshTokenRotation rotation = refreshTokenService.rotate(rawRefreshToken);

        AlmostRichUserDetails userDetails = (AlmostRichUserDetails) userDetailsService.loadUserByUsername(rotation.user().getEmail());

        String accessToken = jwtService.generateAccessToken(userDetails);

        LoginResponse loginResponse = new LoginResponse(accessToken, "Bearer", jwtProperties.accessTokenDuration().toSeconds());

        return new AuthenticationResult(loginResponse,rotation.rawToken());
    }

    public void logout(String rawRefreshToken) {
        refreshTokenService.revoke(rawRefreshToken);
    }
}
