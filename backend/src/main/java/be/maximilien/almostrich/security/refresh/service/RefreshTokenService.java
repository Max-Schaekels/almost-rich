package be.maximilien.almostrich.security.refresh.service;

import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.refresh.entity.RefreshToken;
import be.maximilien.almostrich.security.refresh.repository.RefreshTokenRepository;
import be.maximilien.almostrich.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import be.maximilien.almostrich.exception.security.InvalidRefreshTokenException;
import be.maximilien.almostrich.user.entity.UserStatus;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenGenerator refreshTokenGenerator;
    private final RefreshTokenHasher refreshTokenHasher;
    private final JwtProperties jwtProperties;

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            RefreshTokenGenerator refreshTokenGenerator,
            RefreshTokenHasher refreshTokenHasher,
            JwtProperties jwtProperties
    ) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenGenerator = refreshTokenGenerator;
        this.refreshTokenHasher = refreshTokenHasher;
        this.jwtProperties = jwtProperties;
    }

    @Transactional
    public String create(User user) {
        return createToken(user).rawToken();
    }

    @Transactional
    public RefreshTokenRotation rotate(String rawToken) {
        RefreshToken currentToken = validate(rawToken);

        RefreshTokenCreation replacement = createToken(currentToken.getUser());

        currentToken.replaceWith(replacement.refreshToken());
        refreshTokenRepository.save(currentToken);

        return new RefreshTokenRotation(replacement.rawToken(), currentToken.getUser());
    }

    @Transactional
    public void revoke(String rawToken) {
        String tokenHash = refreshTokenHasher.hash(rawToken);

        refreshTokenRepository
                .findByTokenHash(tokenHash)
                .filter(RefreshToken::isActive)
                .ifPresent(RefreshToken::revoke);
    }

    private RefreshTokenCreation createToken(User user) {
        String rawToken = refreshTokenGenerator.generate();
        String tokenHash = refreshTokenHasher.hash(rawToken);

        OffsetDateTime expiresAt = OffsetDateTime.now().plus(jwtProperties.refreshTokenDuration());

        RefreshToken refreshToken = new RefreshToken(user,tokenHash,expiresAt);

        refreshTokenRepository.save(refreshToken);

        return new RefreshTokenCreation(rawToken, refreshToken);
    }

    private record RefreshTokenCreation(String rawToken,RefreshToken refreshToken) {}

    @Transactional(readOnly = true)
    public RefreshToken validate(String rawToken) {
        String tokenHash = refreshTokenHasher.hash(rawToken);

        RefreshToken refreshToken = refreshTokenRepository
                .findByTokenHash(tokenHash)
                .orElseThrow(InvalidRefreshTokenException::new);

        if (!refreshToken.isActive()) {
            throw new InvalidRefreshTokenException();
        }

        if (refreshToken.getUser().getStatus() != UserStatus.ACTIVE) {
            throw new InvalidRefreshTokenException();
        }

        return refreshToken;
    }
}