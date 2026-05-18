package io.backend.generated.text.detection.repository;

import io.backend.generated.text.detection.entity.TextSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
import io.backend.generated.text.detection.entity.User;

@Repository
public interface TextSubmissionRepository extends JpaRepository<TextSubmission, Long>, JpaSpecificationExecutor<TextSubmission> {

    /** Find all TextSubmission records linked to a specific User. */
    List<TextSubmission> findByUser(User user);

    /** Find by User id — avoids loading the parent object. */
    List<TextSubmission> findByUserId(Long userId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<TextSubmission> findByUser(User user, org.springframework.data.domain.Pageable pageable);
}
