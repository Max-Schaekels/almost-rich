package be.maximilien.almostrich.security.refresh.service;

import be.maximilien.almostrich.security.configuration.JwtProperties;
import be.maximilien.almostrich.security.refresh.entity.RefreshToken;
import be.maximilien.almostrich.security.refresh.repository.RefreshTokenRepository;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.exception.security.InvalidRefreshTokenException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class RefreshTokenServiceTest {

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @Mock
    private RefreshTokenGenerator refreshTokenGenerator;

    @Mock
    private RefreshTokenHasher refreshTokenHasher;

    private RefreshTokenService refreshTokenService;

    @BeforeEach
    void setUp()
    {
        JwtProperties jwtProperties = new JwtProperties(
                "unused-in-this-test",
                "https://almostrich.local",
                "almost-rich-web",
                Duration.ofMinutes(10),
                Duration.ofDays(7)
        );

        refreshTokenService = new RefreshTokenService(
                refreshTokenRepository,
                refreshTokenGenerator,
                refreshTokenHasher,
                jwtProperties
        );
    }

    @Test
    void shouldCreateAndStoreHashedRefreshToken()
    {
        User user = new User("refresh.service@almostrich.local","$2a$10$hashedPassword");

        when(refreshTokenGenerator.generate()).thenReturn("raw-refresh-token");

        when(refreshTokenHasher.hash("raw-refresh-token")).thenReturn("a".repeat(64));

        OffsetDateTime beforeCreation = OffsetDateTime.now();

        String rawToken = refreshTokenService.create(user);

        OffsetDateTime afterCreation = OffsetDateTime.now();

        ArgumentCaptor<RefreshToken> refreshTokenCaptor = ArgumentCaptor.forClass(RefreshToken.class);

        verify(refreshTokenRepository).save(refreshTokenCaptor.capture());

        RefreshToken savedToken = refreshTokenCaptor.getValue();

        assertThat(rawToken).isEqualTo("raw-refresh-token");
        assertThat(savedToken.getUser()).isSameAs(user);
        assertThat(savedToken.getTokenHash()).isEqualTo("a".repeat(64));

        assertThat(savedToken.getExpiresAt())
                .isBetween(
                        beforeCreation.plusDays(7),
                        afterCreation.plusDays(7)
                );
    }

    @Test
    void shouldValidateActiveRefreshTokenForActiveUser()
    {
        User user = new User("refresh.valid@almostrich.local","$2a$10$hashedPassword");

        user.activate();

        RefreshToken refreshToken = new RefreshToken(user,"b".repeat(64),OffsetDateTime.now().plusDays(7));

        when(refreshTokenHasher.hash("raw-refresh-token")).thenReturn("b".repeat(64));

        when(refreshTokenRepository.findByTokenHash("b".repeat(64))).thenReturn(Optional.of(refreshToken));

        RefreshToken result = refreshTokenService.validate("raw-refresh-token");

        assertThat(result).isSameAs(refreshToken);
    }

    @Test
    void shouldRejectUnknownRefreshToken()
    {
        when(refreshTokenHasher.hash("unknown-token")).thenReturn("c".repeat(64));

        when(refreshTokenRepository.findByTokenHash("c".repeat(64))).thenReturn(Optional.empty());

        assertThatThrownBy(() -> refreshTokenService.validate("unknown-token"))
                .isInstanceOf(InvalidRefreshTokenException.class)
                .hasMessage("Le jeton de renouvellement est invalide ou a expiré.");
    }

    @Test
    void shouldRejectExpiredRefreshToken()
    {
        User user = new User("refresh.expired@almostrich.local","$2a$10$hashedPassword");

        user.activate();

        RefreshToken refreshToken = new RefreshToken(user,"d".repeat(64),OffsetDateTime.now().minusDays(1));

        when(refreshTokenHasher.hash("expired-token")).thenReturn("d".repeat(64));

        when(refreshTokenRepository.findByTokenHash("d".repeat(64))).thenReturn(Optional.of(refreshToken));

        assertThatThrownBy(() -> refreshTokenService.validate("expired-token")).isInstanceOf(InvalidRefreshTokenException.class);

    }

    @Test
    void shouldRejectRefreshTokenForInactiveUser()
    {
        User user = new User("refresh.pending@almostrich.local","$2a$10$hashedPassword");

        RefreshToken refreshToken = new RefreshToken(user,"e".repeat(64),OffsetDateTime.now().plusDays(7));

        when(refreshTokenHasher.hash("inactive-user-token")).thenReturn("e".repeat(64));

        when(refreshTokenRepository.findByTokenHash("e".repeat(64))).thenReturn(Optional.of(refreshToken));

        assertThatThrownBy(() -> refreshTokenService.validate("inactive-user-token")).isInstanceOf(InvalidRefreshTokenException.class);
    }

    @Test
    void shouldRotateRefreshToken()
    {
        User user = new User("refresh.rotate@almostrich.local","$2a$10$hashedPassword");

        user.activate();

        RefreshToken currentToken = new RefreshToken(user,"f".repeat(64),OffsetDateTime.now().plusDays(7));

        when(refreshTokenHasher.hash("current-raw-token")).thenReturn("f".repeat(64));

        when(refreshTokenRepository.findByTokenHash("f".repeat(64))).thenReturn(Optional.of(currentToken));

        when(refreshTokenGenerator.generate()).thenReturn("replacement-raw-token");

        when(refreshTokenHasher.hash("replacement-raw-token")).thenReturn("g".repeat(64));

        RefreshTokenRotation rotation = refreshTokenService.rotate("current-raw-token");

        ArgumentCaptor<RefreshToken> refreshTokenCaptor = ArgumentCaptor.forClass(RefreshToken.class);

        verify(refreshTokenRepository, times(2)).save(refreshTokenCaptor.capture());

        RefreshToken replacementToken = refreshTokenCaptor.getAllValues().get(0);

        RefreshToken updatedCurrentToken =  refreshTokenCaptor.getAllValues().get(1);

        assertThat(rotation.rawToken()).isEqualTo("replacement-raw-token");

        assertThat(rotation.user()).isSameAs(user);

        assertThat(replacementToken.getUser()).isSameAs(user);
        assertThat(replacementToken.getTokenHash()).isEqualTo("g".repeat(64));

        assertThat(updatedCurrentToken).isSameAs(currentToken);
        assertThat(updatedCurrentToken.isRevoked()).isTrue();
        assertThat(updatedCurrentToken.getReplacedByToken()).isSameAs(replacementToken);
    }

    @Test
    void shouldRevokeActiveRefreshToken()
    {
        User user = new User("refresh.logout@almostrich.local","$2a$10$hashedPassword");
        user.activate();

        RefreshToken refreshToken = new RefreshToken( user,"h".repeat(64),OffsetDateTime.now().plusDays(7));

        when(refreshTokenHasher.hash("raw-refresh-token")).thenReturn("h".repeat(64));

        when(refreshTokenRepository.findByTokenHash("h".repeat(64))).thenReturn(Optional.of(refreshToken));

        refreshTokenService.revoke("raw-refresh-token");

        assertThat(refreshToken.isRevoked()).isTrue();

        verify(refreshTokenRepository).findByTokenHash("h".repeat(64));
    }

    @Test
    void shouldIgnoreUnknownRefreshTokenWhenRevoking()
    {
        when(refreshTokenHasher.hash("unknown-refresh-token")).thenReturn("i".repeat(64));

        when(refreshTokenRepository.findByTokenHash("i".repeat(64))).thenReturn(Optional.empty());

        refreshTokenService.revoke("unknown-refresh-token");

        verify(refreshTokenRepository).findByTokenHash("i".repeat(64));
    }
}