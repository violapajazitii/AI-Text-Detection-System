package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.ModelEvaluationDTO;
import io.backend.generated.text.detection.entity.ModelEvaluation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ModelEvaluationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ModelEvaluation toEntity(ModelEvaluationDTO dto);

    ModelEvaluationDTO toDto(ModelEvaluation entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(ModelEvaluationDTO dto, @MappingTarget ModelEvaluation entity);
}
