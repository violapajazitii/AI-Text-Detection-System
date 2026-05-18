package io.backend.generated.text.detection.dto;

import jakarta.validation.constraints.*;


/**
 * DatasetDTO DTO.
 */

public class DatasetDTO {

    private Integer id;

    @NotBlank
    @Size(min = 2, max = 50)
    private String name;

    @NotBlank
    private String description;

    protected DatasetDTO() {
    }

    public DatasetDTO(Integer id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
