package be.maximilien.almostrich.user.service;

import be.maximilien.almostrich.user.entity.EmailVerificationToken;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.EmailVerificationTokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import be.maximilien.almostrich.exception.user.InvalidEmailVerificationTokenException;

import java.time.OffsetDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class EmailVerificationServiceTest {

    @Mock
    private EmailVerificationTokenRepository emailVerificationTokenRepository;

    @Mock
    private EmailVerificationTokenGenerator tokenGenerator;

    @Mock
    private EmailVerificationTokenHasher tokenHasher;

    @InjectMocks
    private EmailVerificationService emailVerificationService;

    @Test
    void shouldCreateEmailVerificationToken()
    {
        User user = new User("verification@example.com","hashed-password");

        String rawToken = "raw-verification-token";
        String tokenHash = "a".repeat(64);

        when(tokenGenerator.generate()).thenReturn(rawToken);
        when(tokenHasher.hash(rawToken)).thenReturn(tokenHash);

        String result = emailVerificationService.create(user);

        assertThat(user.getEmailVerificationTokenCount()).isEqualTo(1);

        ArgumentCaptor<EmailVerificationToken> tokenCaptor = ArgumentCaptor.forClass(EmailVerificationToken.class);

        verify(emailVerificationTokenRepository).save(tokenCaptor.capture());

        EmailVerificationToken savedToken = tokenCaptor.getValue();

        assertThat(result).isEqualTo(rawToken);
        assertThat(savedToken.getUser()).isEqualTo(user);
        assertThat(savedToken.getTokenHash()).isEqualTo(tokenHash);
        assertThat(savedToken.getExpiresAt()).isAfter(java.time.OffsetDateTime.now().plusHours(23));
    }

    @Test
    void shouldVerifyEmailAndActivateUser()
    {
        User user = new User("verification@example.com","hashed-password");

        EmailVerificationToken verificationToken = new EmailVerificationToken( user, "a".repeat(64), OffsetDateTime.now().plusHours(1));

        String rawToken = "raw-verification-token";
        String tokenHash = "a".repeat(64);

        when(tokenHasher.hash(rawToken)).thenReturn(tokenHash);
        when(emailVerificationTokenRepository.findByTokenHash(tokenHash)).thenReturn(Optional.of(verificationToken));

        emailVerificationService.verify(rawToken);

        assertThat(user.getStatus().name()).isEqualTo("ACTIVE");
        assertThat(verificationToken.isUsed()).isTrue();
    }

    @Test
    void shouldRejectUnknownVerificationToken()
    {
        String rawToken = "unknown-token";
        String tokenHash = "b".repeat(64);

        when(tokenHasher.hash(rawToken)).thenReturn(tokenHash);
        when(emailVerificationTokenRepository.findByTokenHash(tokenHash)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> emailVerificationService.verify(rawToken)).isInstanceOf(InvalidEmailVerificationTokenException.class);
    }

    @Test
    void shouldRejectExpiredVerificationToken()
    {
        User user = new User("expired@example.com","hashed-password");

        EmailVerificationToken verificationToken = new EmailVerificationToken(user,"c".repeat(64),OffsetDateTime.now().minusMinutes(1));

        String rawToken = "expired-token";
        String tokenHash = "c".repeat(64);

        when(tokenHasher.hash(rawToken)).thenReturn(tokenHash);
        when(emailVerificationTokenRepository.findByTokenHash(tokenHash)).thenReturn(Optional.of(verificationToken));

        assertThatThrownBy(() -> emailVerificationService.verify(rawToken)).isInstanceOf(InvalidEmailVerificationTokenException.class);

        assertThat(user.getStatus().name()).isEqualTo("PENDING");
        assertThat(verificationToken.isUsed()).isFalse();
    }

    @Test
    void shouldRejectUsedVerificationToken()
    {
        User user = new User("used@example.com","hashed-password");

        EmailVerificationToken verificationToken = new EmailVerificationToken(user,"d".repeat(64), OffsetDateTime.now().plusHours(1));

        verificationToken.markAsUsed();

        String rawToken = "used-token";
        String tokenHash = "d".repeat(64);

        when(tokenHasher.hash(rawToken)).thenReturn(tokenHash);
        when(emailVerificationTokenRepository.findByTokenHash(tokenHash)).thenReturn(Optional.of(verificationToken));

        assertThatThrownBy(() -> emailVerificationService.verify(rawToken)).isInstanceOf(InvalidEmailVerificationTokenException.class);

        assertThat(user.getStatus().name()).isEqualTo("PENDING");
    }

    @Test
    void shouldRejectRevokedVerificationToken()
    {
        User user = new User("revoked@example.com","hashed-password");

        EmailVerificationToken verificationToken = new EmailVerificationToken(user,"e".repeat(64),OffsetDateTime.now().plusHours(1));

        verificationToken.revoke();

        String rawToken = "revoked-token";
        String tokenHash = "e".repeat(64);

        when(tokenHasher.hash(rawToken)).thenReturn(tokenHash);
        when(emailVerificationTokenRepository.findByTokenHash(tokenHash)).thenReturn(Optional.of(verificationToken));

        assertThatThrownBy(() -> emailVerificationService.verify(rawToken)).isInstanceOf(InvalidEmailVerificationTokenException.class);

        assertThat(user.getStatus().name()).isEqualTo("PENDING");
    }
}