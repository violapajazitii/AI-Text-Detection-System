package io.backend.generated.text.detection.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * ModelEvaluationDTO DTO.
 */

public class ModelEvaluationDTO {

    private Integer id;

    private BigDecimal accuracy;

    private BigDecimal precision;

    private BigDecimal recall;

    private BigDecimal f1Score;

    protected ModelEvaluationDTO() {
    }

    public ModelEvaluationDTO(Integer id, BigDecimal accuracy, BigDecimal precision, BigDecimal recall, BigDecimal f1Score) {
        this.id = id;
        this.accuracy = accuracy;
        this.precision = precision;
        this.recall = recall;
        this.f1Score = f1Score;
    }

    public Integer getId() {
        return id;
    }

    public BigDecimal getAccuracy() {
        return accuracy;
    }

    public BigDecimal getPrecision() {
        return precision;
    }

    public BigDecimal getRecall() {
        return recall;
    }

    public BigDecimal getF1Score() {
        return f1Score;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setAccuracy(BigDecimal accuracy) {
        this.accuracy = accuracy;
    }

    public void setPrecision(BigDecimal precision) {
        this.precision = precision;
    }

    public void setRecall(BigDecimal recall) {
        this.recall = recall;
    }

    public void setF1Score(BigDecimal f1Score) {
        this.f1Score = f1Score;
    }

}
