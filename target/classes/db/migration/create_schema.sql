-- ===============================
-- Таблица юзеров
-- ===============================
CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(50) NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL CHECK (role IN ('USER', 'ADMIN')),
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       last_login TIMESTAMP
);

-- ===============================
-- Таблица карт
-- ===============================
CREATE TABLE cards (
                       id BIGSERIAL PRIMARY KEY,
                       card_number VARCHAR(19) NOT NULL UNIQUE,          -- зашифрованный номер карты
                       masked_number VARCHAR(19) NOT NULL,               -- **** **** **** 1234
                       owner_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                       expiration_date DATE NOT NULL,
                       status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE','BLOCKED','EXPIRED')),
                       balance NUMERIC(15,2) NOT NULL DEFAULT 0,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP
);

-- ===============================
-- Таблица переводов
-- ===============================
CREATE TABLE transfers (
                           id BIGSERIAL PRIMARY KEY,
                           from_card_id BIGINT NOT NULL REFERENCES cards(id),
                           to_card_id BIGINT NOT NULL REFERENCES cards(id),
                           amount NUMERIC(15,2) NOT NULL CHECK (amount > 0),
                           status VARCHAR(20) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING','COMPLETED','FAILED')),
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           completed_at TIMESTAMP
);

-- ===============================
-- Индексы для ускорения запросов
-- ===============================
CREATE INDEX idx_cards_owner ON cards(owner_id);
CREATE INDEX idx_transfers_from_to ON transfers(from_card_id, to_card_id);
