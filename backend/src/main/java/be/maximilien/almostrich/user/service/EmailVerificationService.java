package be.maximilien.almostrich.user.service;

import be.maximilien.almostrich.user.entity.EmailVerificationToken;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.EmailVerificationTokenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import be.maximilien.almostrich.exception.user.InvalidEmailVerificationTokenException;

import java.time.OffsetDateTime;

@Service
public class EmailVerificationService {

    private static final long TOKEN_VALIDITY_HOURS = 24;

    private final EmailVerificationTokenRepository emailVerificationTokenRepository;
    private final EmailVerificationTokenGenerator tokenGenerator;
    private final EmailVerificationTokenHasher tokenHasher;

    public EmailVerificationService(EmailVerificationTokenRepository emailVerificationTokenRepository, EmailVerificationTokenGenerator tokenGenerator, EmailVerificationTokenHasher tokenHasher) {
        this.emailVerificationTokenRepository = emailVerificationTokenRepository;
        this.tokenGenerator = tokenGenerator;
        this.tokenHasher = tokenHasher;
    }

    @Transactional
    public String create(User user) {
        String rawToken = tokenGenerator.generate();
        String tokenHash = tokenHasher.hash(rawToken);
        OffsetDateTime expiresAt = OffsetDateTime.now().plusHours(TOKEN_VALIDITY_HOURS);

        EmailVerificationToken verificationToken = new EmailVerificationToken(user, tokenHash, expiresAt);

        user.incrementEmailVerificationTokenCount();

        emailVerificationTokenRepository.save(verificationToken);

        return rawToken;
    }

    @Transactional
    public void verify(String rawToken) {
        String tokenHash = tokenHasher.hash(rawToken);

        EmailVerificationToken verificationToken = emailVerificationTokenRepository.findByTokenHash(tokenHash).orElseThrow(InvalidEmailVerificationTokenException::new);

        if (!verificationToken.isActive())
        {
            throw new InvalidEmailVerificationTokenException();
        }

        User user = verificationToken.getUser();

        user.activate();
        verificationToken.markAsUsed();
    }
}