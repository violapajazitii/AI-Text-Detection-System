package io.backend.generated.text.detection.mapper;

import io.backend.generated.text.detection.dto.TextSubmissionDTO;
import io.backend.generated.text.detection.entity.TextSubmission;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TextSubmissionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    TextSubmission toEntity(TextSubmissionDTO dto);

    TextSubmissionDTO toDto(TextSubmission entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(TextSubmissionDTO dto, @MappingTarget TextSubmission entity);
}
