package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.EmailVerificationToken;
import be.maximilien.almostrich.user.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class EmailVerificationTokenRepositoryTest {

    @Autowired
    private EmailVerificationTokenRepository emailVerificationTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldFindEmailVerificationTokenByHash()
    {
        User user = new User("verification@example.com","hashed-password");
        user = userRepository.save(user);

        EmailVerificationToken token = new EmailVerificationToken( user,"a".repeat(64), OffsetDateTime.now().plusHours(24));

        emailVerificationTokenRepository.save(token);

        Optional<EmailVerificationToken> result = emailVerificationTokenRepository.findByTokenHash("a".repeat(64));

        assertThat(result).isPresent();
        assertThat(result.get().getUser().getId()).isEqualTo(user.getId());
    }

    @Test
    void shouldReturnEmptyWhenTokenHashDoesNotExist()
    {
        Optional<EmailVerificationToken> result = emailVerificationTokenRepository.findByTokenHash("b".repeat(64));

        assertThat(result).isEmpty();
    }

    @Test
    void shouldFindLatestEmailVerificationTokenByUserId()
    {
        User user = new User("latest-token@example.com", "hashed-password");
        user = userRepository.save(user);

        EmailVerificationToken olderToken = new EmailVerificationToken(user,"c".repeat(64),OffsetDateTime.now().plusHours(24));
        emailVerificationTokenRepository.save(olderToken);

        EmailVerificationToken latestToken = new EmailVerificationToken(user,"d".repeat(64),OffsetDateTime.now().plusHours(24));
        emailVerificationTokenRepository.save(latestToken);

        Optional<EmailVerificationToken> result = emailVerificationTokenRepository.findFirstByUserIdOrderByCreatedAtDescIdDesc(user.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getTokenHash()).isEqualTo("d".repeat(64));
    }

    @Test
    void shouldFindOnlyActiveEmailVerificationTokensByUserId()
    {
        User user = new User("active-tokens@example.com", "hashed-password");
        user = userRepository.save(user);

        OffsetDateTime now = OffsetDateTime.now();

        EmailVerificationToken activeToken = new EmailVerificationToken(user,"e".repeat(64),now.plusHours(24));

        EmailVerificationToken expiredToken = new EmailVerificationToken(user,"f".repeat(64),now.minusHours(1));

        EmailVerificationToken revokedToken = new EmailVerificationToken(user,"a".repeat(64),now.plusHours(24));
        revokedToken.revoke();

        EmailVerificationToken usedToken = new EmailVerificationToken(user,"b".repeat(64),now.plusHours(24));
        usedToken.markAsUsed();

        emailVerificationTokenRepository.saveAll(List.of(activeToken, expiredToken, revokedToken, usedToken));

        List<EmailVerificationToken> result = emailVerificationTokenRepository.findActiveTokensByUserId(user.getId(),now);

        assertThat(result)
                .extracting(EmailVerificationToken::getTokenHash)
                .containsExactly("e".repeat(64));
    }

}