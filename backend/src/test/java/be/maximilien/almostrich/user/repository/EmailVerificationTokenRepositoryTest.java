package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.EmailVerificationToken;
import be.maximilien.almostrich.user.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import java.time.OffsetDateTime;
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
    void shouldFindEmailVerificationTokenByHash() {
        User user = new User("verification@example.com","hashed-password");
        user = userRepository.save(user);

        EmailVerificationToken token = new EmailVerificationToken( user,"a".repeat(64), OffsetDateTime.now().plusHours(24));

        emailVerificationTokenRepository.save(token);

        Optional<EmailVerificationToken> result = emailVerificationTokenRepository.findByTokenHash("a".repeat(64));

        assertThat(result).isPresent();
        assertThat(result.get().getUser().getId()).isEqualTo(user.getId());
    }

    @Test
    void shouldReturnEmptyWhenTokenHashDoesNotExist() {
        Optional<EmailVerificationToken> result = emailVerificationTokenRepository.findByTokenHash("b".repeat(64));

        assertThat(result).isEmpty();
    }
}