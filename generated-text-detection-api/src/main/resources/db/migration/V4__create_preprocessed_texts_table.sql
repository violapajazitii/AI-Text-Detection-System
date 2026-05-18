-- V4 create preprocessed_texts
CREATE TABLE preprocessed_texts (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    id INTEGER NOT NULL,
    text VARCHAR(255) NOT NULL,
    textSubmission_id BIGINT
);

ALTER TABLE preprocessed_texts ADD CONSTRAINT fk_preprocessed_texts_textSubmission_id FOREIGN KEY (textSubmission_id) REFERENCES text_submissions(id);
