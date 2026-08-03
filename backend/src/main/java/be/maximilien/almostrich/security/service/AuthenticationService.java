package be.maximilien.almostrich.security.service;


import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.dto.LoginRequest;
import be.maximilien.almostrich.security.dto.LoginResponse;
import be.maximilien.almostrich.security.jwt.JwtService;
import be.maximilien.almostrich.security.user.AlmostRichUserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import be.maximilien.almostrich.exception.security.InvalidAuthenticationException;
import org.springframework.security.core.AuthenticationException;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;

    public AuthenticationService(AuthenticationManager authenticationManager, JwtService jwtService, JwtProperties jwtProperties) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.jwtProperties = jwtProperties;
    }

    public LoginResponse login(LoginRequest request) {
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

        return new LoginResponse(accessToken, "Bearer", jwtProperties.accessTokenDuration().toSeconds());
    }
}
