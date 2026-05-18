-- V6 create detection_models
CREATE TABLE detection_models (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    id INTEGER NOT NULL,
    name VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL
);

