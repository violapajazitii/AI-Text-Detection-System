package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.DatasetDTO;
import io.backend.generated.text.detection.entity.Dataset;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DatasetMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Dataset toEntity(DatasetDTO dto);

    DatasetDTO toDto(Dataset entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(DatasetDTO dto, @MappingTarget Dataset entity);
}
