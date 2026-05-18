package io.backend.generated.text.detection.service;

import io.backend.generated.text.detection.dto.ModelEvaluationDTO;
import io.backend.generated.text.detection.entity.ModelEvaluation;
import io.backend.generated.text.detection.error.ResourceNotFoundException;
import io.backend.generated.text.detection.mapper.ModelEvaluationMapper;
import io.backend.generated.text.detection.repository.ModelEvaluationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ModelEvaluationServiceTest {

    @Mock
    private ModelEvaluationRepository repository;

    @Mock
    private ModelEvaluationMapper mapper;

    @InjectMocks
    private ModelEvaluationService service;

    private ModelEvaluation entity;
    private ModelEvaluationDTO dto;

    @BeforeEach
    void setUp() {
        entity = new ModelEvaluation();
        dto    = new ModelEvaluationDTO();
    }

    @Test
    void create_savesAndReturnsDto() {
        when(mapper.toEntity(dto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toDto(entity)).thenReturn(dto);

        ModelEvaluationDTO result = service.create(dto);

        assertThat(result).isNotNull();
        verify(repository).save(entity);
    }

    @Test
    void findById_returnsDto_whenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDto(entity)).thenReturn(dto);

        ModelEvaluationDTO result = service.findById(1L);

        assertThat(result).isNotNull();
    }

    @Test
    void findById_throwsResourceNotFoundException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("ModelEvaluation");
    }

    @Test
    void delete_deletesEntity_whenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        service.delete(1L);

        verify(repository).delete(entity);
    }

    @Test
    void delete_throwsResourceNotFoundException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
