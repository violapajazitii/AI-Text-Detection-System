package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.DetectionResultDTO;
import io.backend.generated.text.detection.entity.DetectionResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DetectionResultMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    DetectionResult toEntity(DetectionResultDTO dto);

    DetectionResultDTO toDto(DetectionResult entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(DetectionResultDTO dto, @MappingTarget DetectionResult entity);
}
