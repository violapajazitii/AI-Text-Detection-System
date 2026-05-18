package io.backend.generated.text.detection.dto;

import jakarta.validation.constraints.*;


/**
 * PreprocessedTextDTO DTO.
 */

public class PreprocessedTextDTO {

    private Integer id;

    @NotBlank
    private String text;

    protected PreprocessedTextDTO() {
    }

    public PreprocessedTextDTO(Integer id, String text) {
        this.id = id;
        this.text = text;
    }

    public Integer getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setText(String text) {
        this.text = text;
    }

}
