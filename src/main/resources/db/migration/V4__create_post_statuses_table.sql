CREATE TABLE IF NOT EXISTS post_statuses
(
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
    );

INSERT INTO post_statuses (name)
VALUES ('ACTIVE'),
       ('UNDER_REVIEW'),
       ('DELETED');