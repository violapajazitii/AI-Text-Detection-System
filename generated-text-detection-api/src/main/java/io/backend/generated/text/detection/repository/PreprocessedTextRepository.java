package io.backend.generated.text.detection.repository;

import io.backend.generated.text.detection.entity.PreprocessedText;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
import io.backend.generated.text.detection.entity.TextSubmission;

@Repository
public interface PreprocessedTextRepository extends JpaRepository<PreprocessedText, Long>, JpaSpecificationExecutor<PreprocessedText> {

    /** Find all PreprocessedText records linked to a specific TextSubmission. */
    List<PreprocessedText> findByTextSubmission(TextSubmission textSubmission);

    /** Find by TextSubmission id — avoids loading the parent object. */
    List<PreprocessedText> findByTextSubmissionId(Long textSubmissionId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<PreprocessedText> findByTextSubmission(TextSubmission textSubmission, org.springframework.data.domain.Pageable pageable);
}
