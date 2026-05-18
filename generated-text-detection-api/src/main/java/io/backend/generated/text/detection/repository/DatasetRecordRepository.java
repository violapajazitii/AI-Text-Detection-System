package io.backend.generated.text.detection.repository;

import io.backend.generated.text.detection.entity.DatasetRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;
import io.backend.generated.text.detection.entity.Dataset;

@Repository
public interface DatasetRecordRepository extends JpaRepository<DatasetRecord, Long>, JpaSpecificationExecutor<DatasetRecord> {

    /** Find all DatasetRecord records linked to a specific Dataset. */
    List<DatasetRecord> findByDataset(Dataset dataset);

    /** Find by Dataset id — avoids loading the parent object. */
    List<DatasetRecord> findByDatasetId(Long datasetId);

    /** Paginated version for large result sets. */
    org.springframework.data.domain.Page<DatasetRecord> findByDataset(Dataset dataset, org.springframework.data.domain.Pageable pageable);
}
