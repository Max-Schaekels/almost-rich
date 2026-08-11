ALTER TABLE users
    ADD COLUMN email_verification_token_count INTEGER NOT NULL DEFAULT 0;

UPDATE users u
SET email_verification_token_count = (
    SELECT COUNT(*)
    FROM email_verification_tokens evt
    WHERE evt.user_id = u.id
);

ALTER TABLE users
    ADD CONSTRAINT chk_users_email_verification_token_count
        CHECK (email_verification_token_count >= 0);