ALTER TABLE refresh_tokens
ALTER COLUMN token_hash TYPE VARCHAR(64)
        USING TRIM(token_hash);

ALTER TABLE refresh_tokens
    ADD CONSTRAINT chk_refresh_tokens_token_hash_length
        CHECK (CHAR_LENGTH(token_hash) = 64);