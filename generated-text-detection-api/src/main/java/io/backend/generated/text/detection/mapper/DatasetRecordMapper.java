package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.DatasetRecordDTO;
import io.backend.generated.text.detection.entity.DatasetRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DatasetRecordMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    DatasetRecord toEntity(DatasetRecordDTO dto);

    DatasetRecordDTO toDto(DatasetRecord entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(DatasetRecordDTO dto, @MappingTarget DatasetRecord entity);
}
