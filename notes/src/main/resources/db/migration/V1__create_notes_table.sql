CREATE TABLE notes (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       text TEXT,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);