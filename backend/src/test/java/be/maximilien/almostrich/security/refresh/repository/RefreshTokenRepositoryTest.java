package be.maximilien.almostrich.security.refresh.repository;

import be.maximilien.almostrich.security.refresh.entity.RefreshToken;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.UserRepository;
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
class RefreshTokenRepositoryTest {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAndFindRefreshTokenByHash() {
        User user = userRepository.save(new User("refresh.test@almostrich.local","$2a$10$hashedPassword"));

        RefreshToken refreshToken = refreshTokenRepository.save( new RefreshToken(user,"a".repeat(64),OffsetDateTime.now().plusDays(7)));

        Optional<RefreshToken> result = refreshTokenRepository.findByTokenHash("a".repeat(64));

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(refreshToken.getId());
        assertThat(result.get().getUser().getId()).isEqualTo(user.getId());
        assertThat(result.get().isActive()).isTrue();
    }

    @Test
    void shouldCountOnlyActiveRefreshTokensForUser() {
        User user = userRepository.save(new User("count.test@almostrich.local","$2a$10$hashedPassword"));

        RefreshToken activeToken = new RefreshToken(user,"b".repeat(64),OffsetDateTime.now().plusDays(7));

        RefreshToken expiredToken = new RefreshToken(user,"c".repeat(64),OffsetDateTime.now().minusDays(1));

        refreshTokenRepository.save(activeToken);
        refreshTokenRepository.save(expiredToken);

        long activeTokenCount = refreshTokenRepository.countByUserIdAndRevokedAtIsNullAndExpiresAtAfter(user.getId(),OffsetDateTime.now());

        assertThat(activeTokenCount).isEqualTo(1);
    }
}
