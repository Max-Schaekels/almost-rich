package be.maximilien.almostrich.security.refresh.repository;

import be.maximilien.almostrich.security.refresh.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.Optional;


public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByTokenHash(String token);

    long countByUserIdAndRevokedAtIsNullAndExpiresAtAfter(Long userId, OffsetDateTime now);

    long deleteByRevokedAtBeforeOrExpiresAtBefore(OffsetDateTime revokedBefore,OffsetDateTime expiredBefore);
}
