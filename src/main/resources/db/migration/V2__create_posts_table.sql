CREATE TABLE IF NOT EXISTS posts
(
    id        BIGSERIAL PRIMARY KEY,
    content   TEXT      NOT NULL,
    created   TIMESTAMP NOT NULL,
    updated   TIMESTAMP NOT NULL,
    writer_id BIGINT    NOT NULL REFERENCES writer (id) ON DELETE CASCADE,
    status    INT       NOT NULL
    );