package io.backend.generated.text.detection.repository;

import io.backend.generated.text.detection.entity.DetectionResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
import io.backend.generated.text.detection.entity.TextSubmission;
import io.backend.generated.text.detection.entity.DetectionModel;

@Repository
public interface DetectionResultRepository extends JpaRepository<DetectionResult, Long>, JpaSpecificationExecutor<DetectionResult> {

    /** Find all DetectionResult records linked to a specific TextSubmission. */
    List<DetectionResult> findByTextSubmission(TextSubmission textSubmission);

    /** Find by TextSubmission id — avoids loading the parent object. */
    List<DetectionResult> findByTextSubmissionId(Long textSubmissionId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<DetectionResult> findByTextSubmission(TextSubmission textSubmission, org.springframework.data.domain.Pageable pageable);

    /** Find all DetectionResult records linked to a specific DetectionModel. */
    List<DetectionResult> findByDetectionModel(DetectionModel detectionModel);

    /** Find by DetectionModel id — avoids loading the parent object. */
    List<DetectionResult> findByDetectionModelId(Long detectionModelId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<DetectionResult> findByDetectionModel(DetectionModel detectionModel, org.springframework.data.domain.Pageable pageable);
}
