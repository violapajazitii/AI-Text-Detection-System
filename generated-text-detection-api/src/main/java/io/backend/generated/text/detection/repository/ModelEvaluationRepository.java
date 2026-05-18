package io.backend.generated.text.detection.repository;

import io.backend.generated.text.detection.entity.ModelEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
import io.backend.generated.text.detection.entity.DetectionModel;
import io.backend.generated.text.detection.entity.Dataset;

@Repository
public interface ModelEvaluationRepository extends JpaRepository<ModelEvaluation, Long>, JpaSpecificationExecutor<ModelEvaluation> {

    /** Find all ModelEvaluation records linked to a specific DetectionModel. */
    List<ModelEvaluation> findByDetectionModel(DetectionModel detectionModel);

    /** Find by DetectionModel id — avoids loading the parent object. */
    List<ModelEvaluation> findByDetectionModelId(Long detectionModelId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<ModelEvaluation> findByDetectionModel(DetectionModel detectionModel, org.springframework.data.domain.Pageable pageable);

    /** Find all ModelEvaluation records linked to a specific Dataset. */
    List<ModelEvaluation> findByDataset(Dataset dataset);

    /** Find by Dataset id — avoids loading the parent object. */
    List<ModelEvaluation> findByDatasetId(Long datasetId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<ModelEvaluation> findByDataset(Dataset dataset, org.springframework.data.domain.Pageable pageable);
}
