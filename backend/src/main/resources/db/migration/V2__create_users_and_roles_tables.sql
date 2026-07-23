CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_users_email  UNIQUE (email),
    CONSTRAINT chk_users_status
        CHECK (status IN ('PENDING', 'ACTIVE', 'DISABLED', 'LOCKED', 'CLOSED'))
);

CREATE TABLE roles(
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL,
    label VARCHAR(100) NOT NULL,

    CONSTRAINT uq_roles_code  UNIQUE (code)
);

CREATE TABLE role_assignments(
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL ,
    role_id BIGINT NOT NULL ,
    assigned_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_role_assignments_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE ,
    CONSTRAINT fk_role_assignments_role FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE  RESTRICT ,
    CONSTRAINT uq_role_assignments_user_role UNIQUE (user_id,role_id)
);

INSERT INTO roles(code, label) VALUES ('CUSTOMER','Client');
INSERT INTO roles(code, label) VALUES ('ADMIN','Administrateur technique');
INSERT INTO roles(code, label) VALUES ('SUPPORT','Support technique');
INSERT INTO roles(code, label) VALUES ('SUPERVISOR','Superviseur');
INSERT INTO roles(code, label) VALUES ('PRIVACY_OFFICIER','Responsable de la confidentialité');


