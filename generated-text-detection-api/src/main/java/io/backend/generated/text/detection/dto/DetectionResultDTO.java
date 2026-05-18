package io.backend.generated.text.detection.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DetectionResultDTO DTO.
 */

public class DetectionResultDTO {

    private Integer id;

    @NotBlank
    private String result;

    private BigDecimal confidenceScore;

    private LocalDateTime analysisDate;

    protected DetectionResultDTO() {
    }

    public DetectionResultDTO(Integer id, String result, BigDecimal confidenceScore, LocalDateTime analysisDate) {
        this.id = id;
        this.result = result;
        this.confidenceScore = confidenceScore;
        this.analysisDate = analysisDate;
    }

    public Integer getId() {
        return id;
    }

    public String getResult() {
        return result;
    }

    public BigDecimal getConfidenceScore() {
        return confidenceScore;
    }

    public LocalDateTime getAnalysisDate() {
        return analysisDate;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public void setConfidenceScore(BigDecimal confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public void setAnalysisDate(LocalDateTime analysisDate) {
        this.analysisDate = analysisDate;
    }

}
