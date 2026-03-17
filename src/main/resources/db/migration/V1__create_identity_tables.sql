CREATE TABLE invites (
     id UUID PRIMARY KEY,
     email VARCHAR(255) NOT NULL,
     token_hash VARCHAR(255) NOT NULL UNIQUE,
     role VARCHAR(50) NOT NULL,
     expires_at TIMESTAMP NOT NULL,
     used BOOLEAN NOT NULL DEFAULT false,
     created_at TIMESTAMP NOT NULL DEFAULT now()
);