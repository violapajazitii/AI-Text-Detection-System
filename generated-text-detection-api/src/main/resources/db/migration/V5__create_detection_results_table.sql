-- V5 create detection_results
CREATE TABLE detection_results (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    id INTEGER NOT NULL,
    result VARCHAR(255) NOT NULL,
    confidenceScore DECIMAL(19,2) NOT NULL,
    analysisDate TIMESTAMP NOT NULL,
    textSubmission_id BIGINT,
    detectionModel_id BIGINT
);

ALTER TABLE detection_results ADD CONSTRAINT fk_detection_results_textSubmission_id FOREIGN KEY (textSubmission_id) REFERENCES text_submissions(id);
ALTER TABLE detection_results ADD CONSTRAINT fk_detection_results_detectionModel_id FOREIGN KEY (detectionModel_id) REFERENCES detection_models(id);
