package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.EmailVerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.Optional;

public interface EmailVerificationTokenRepository extends JpaRepository<EmailVerificationToken, Long> {

    Optional<EmailVerificationToken> findByTokenHash(String tokenHash);

    @Modifying
    @Query("""
            DELETE FROM EmailVerificationToken token
            WHERE token.usedAt < :threshold
               OR token.revokedAt < :threshold
               OR token.expiresAt < :threshold
            """)
    long deleteOldTokens(@Param("threshold") OffsetDateTime threshold);
}