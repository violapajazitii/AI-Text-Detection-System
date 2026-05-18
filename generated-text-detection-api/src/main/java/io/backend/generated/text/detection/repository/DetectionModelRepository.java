package io.backend.generated.text.detection.repository;

import io.backend.generated.text.detection.entity.DetectionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface DetectionModelRepository extends JpaRepository<DetectionModel, Long>, JpaSpecificationExecutor<DetectionModel> {
}
