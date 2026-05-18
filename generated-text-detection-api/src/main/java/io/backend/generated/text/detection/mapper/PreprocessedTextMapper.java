package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.PreprocessedTextDTO;
import io.backend.generated.text.detection.entity.PreprocessedText;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PreprocessedTextMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    PreprocessedText toEntity(PreprocessedTextDTO dto);

    PreprocessedTextDTO toDto(PreprocessedText entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(PreprocessedTextDTO dto, @MappingTarget PreprocessedText entity);
}
