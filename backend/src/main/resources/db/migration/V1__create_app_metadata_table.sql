CREATE TABLE app_metadata (
                              id BIGSERIAL PRIMARY KEY,
                              metadata_key VARCHAR(100) NOT NULL UNIQUE,
                              metadata_value VARCHAR(255) NOT NULL,
                              created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);