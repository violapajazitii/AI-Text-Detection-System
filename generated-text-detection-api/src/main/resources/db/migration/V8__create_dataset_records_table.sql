-- V8 create dataset_records
CREATE TABLE dataset_records (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    id INTEGER NOT NULL,
    text VARCHAR(255) NOT NULL,
    dataset_id BIGINT
);

ALTER TABLE dataset_records ADD CONSTRAINT fk_dataset_records_dataset_id FOREIGN KEY (dataset_id) REFERENCES datasets(id);
