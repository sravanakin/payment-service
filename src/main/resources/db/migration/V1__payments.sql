CREATE TABLE payments (
 id UUID PRIMARY KEY,
 idempotency_key VARCHAR(128) NOT NULL UNIQUE,
 amount NUMERIC(19,2) NOT NULL,
 currency VARCHAR(3) NOT NULL,
 status VARCHAR(20) NOT NULL,
 version BIGINT NOT NULL DEFAULT 0,
 CONSTRAINT positive_amount CHECK (amount > 0)
);
