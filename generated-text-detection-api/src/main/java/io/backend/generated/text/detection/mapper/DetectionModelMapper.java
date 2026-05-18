package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.DetectionModelDTO;
import io.backend.generated.text.detection.entity.DetectionModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DetectionModelMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    DetectionModel toEntity(DetectionModelDTO dto);

    DetectionModelDTO toDto(DetectionModel entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(DetectionModelDTO dto, @MappingTarget DetectionModel entity);
}
