-- V3 create text_submissions
CREATE TABLE text_submissions (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    id INTEGER NOT NULL,
    text VARCHAR(255) NOT NULL,
    submissionDate TIMESTAMP NOT NULL,
    user_id BIGINT
);

ALTER TABLE text_submissions ADD CONSTRAINT fk_text_submissions_user_id FOREIGN KEY (user_id) REFERENCES users(id);
