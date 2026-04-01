CREATE TABLE courses
(
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    price       NUMERIC      NOT NULL,
    description TEXT
);