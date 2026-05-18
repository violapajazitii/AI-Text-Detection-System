-- V9 create model_evaluations
CREATE TABLE model_evaluations (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    id INTEGER NOT NULL,
    accuracy DECIMAL(19,2) NOT NULL,
    precision DECIMAL(19,2) NOT NULL,
    recall DECIMAL(19,2) NOT NULL,
    f1Score DECIMAL(19,2) NOT NULL,
    detectionModel_id BIGINT,
    dataset_id BIGINT
);

ALTER TABLE model_evaluations ADD CONSTRAINT fk_model_evaluations_detectionModel_id FOREIGN KEY (detectionModel_id) REFERENCES detection_models(id);
ALTER TABLE model_evaluations ADD CONSTRAINT fk_model_evaluations_dataset_id FOREIGN KEY (dataset_id) REFERENCES datasets(id);
