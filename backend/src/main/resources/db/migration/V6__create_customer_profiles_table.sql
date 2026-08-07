CREATE TABLE customer_profiles
(
    id            BIGSERIAL PRIMARY KEY,
    user_id       BIGINT                   NOT NULL,
    first_name    VARCHAR(100)             NOT NULL,
    last_name     VARCHAR(100)             NOT NULL,
    birth_date    DATE                     NOT NULL,
    country_code  CHAR(2)                  NOT NULL,
    postal_code   VARCHAR(10)              NOT NULL,
    city          VARCHAR(100)             NOT NULL,
    address_line1 VARCHAR(255)              NOT NULL,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_customer_profiles_user
        UNIQUE (user_id),

    CONSTRAINT fk_customer_profiles_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE,

    CONSTRAINT chk_customer_profiles_country_code
        CHECK (country_code ~ '^[A-Z]{2}$')
    );