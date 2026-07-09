CREATE TABLE users (
    id VARCHAR(36) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    pix_key VARCHAR(255) NOT NULL,
    avatar_initials VARCHAR(255) NOT NULL,
    password_hash VARCHAR(255) NOT NULL
);

CREATE TABLE accounts (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL UNIQUE REFERENCES users (id),
    balance NUMERIC(14, 2) NOT NULL,
    savings_goal NUMERIC(14, 2) NOT NULL,
    savings_current NUMERIC(14, 2) NOT NULL
);

CREATE TABLE transactions (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(36) NOT NULL REFERENCES accounts (id),
    type VARCHAR(3) NOT NULL,
    title VARCHAR(255) NOT NULL,
    subtitle VARCHAR(255) NOT NULL,
    amount NUMERIC(14, 2) NOT NULL,
    category VARCHAR(32) NOT NULL,
    occurred_at TIMESTAMP NOT NULL
);

CREATE INDEX idx_transactions_account_id ON transactions (account_id);
CREATE INDEX idx_transactions_category ON transactions (category);

CREATE TABLE pix_contacts (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL REFERENCES users (id),
    name VARCHAR(255) NOT NULL,
    pix_key VARCHAR(255) NOT NULL,
    initials VARCHAR(4) NOT NULL
);

CREATE INDEX idx_pix_contacts_user_id ON pix_contacts (user_id);

CREATE TABLE virtual_cards (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL UNIQUE REFERENCES users (id),
    holder VARCHAR(255) NOT NULL,
    number VARCHAR(16) NOT NULL,
    expiry VARCHAR(5) NOT NULL,
    brand VARCHAR(255) NOT NULL,
    blocked BOOLEAN NOT NULL,
    credit_limit NUMERIC(14, 2) NOT NULL,
    used NUMERIC(14, 2) NOT NULL
);

CREATE TABLE investment_products (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL REFERENCES users (id),
    name VARCHAR(255) NOT NULL,
    type VARCHAR(255) NOT NULL,
    amount NUMERIC(14, 2) NOT NULL,
    monthly_yield NUMERIC(14, 2) NOT NULL,
    rate VARCHAR(255) NOT NULL,
    risk VARCHAR(255) NOT NULL
);

CREATE INDEX idx_investment_products_user_id ON investment_products (user_id);
