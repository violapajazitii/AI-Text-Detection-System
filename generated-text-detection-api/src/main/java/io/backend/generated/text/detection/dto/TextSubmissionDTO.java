package io.backend.generated.text.detection.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

/**
 * TextSubmissionDTO DTO.
 */

public class TextSubmissionDTO {

    private Integer id;

    @NotBlank
    private String text;

    private LocalDateTime submissionDate;

    protected TextSubmissionDTO() {
    }

    public TextSubmissionDTO(Integer id, String text, LocalDateTime submissionDate) {
        this.id = id;
        this.text = text;
        this.submissionDate = submissionDate;
    }

    public Integer getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public LocalDateTime getSubmissionDate() {
        return submissionDate;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setSubmissionDate(LocalDateTime submissionDate) {
        this.submissionDate = submissionDate;
    }

}
