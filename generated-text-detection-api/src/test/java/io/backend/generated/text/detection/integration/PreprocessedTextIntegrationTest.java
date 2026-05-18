package io.backend.generated.text.detection.integration;

import io.backend.generated.text.detection.dto.PreprocessedTextDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PreprocessedTextIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void contextLoads() {
        // Ensures Spring context starts successfully with all beans
    }

    @Test
    void getAll_returnsOk() throws Exception {
        mockMvc.perform(get("/api/preprocessed-texts"))
               .andExpect(status().isOk())
               .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }

    @Test
    void getById_returnsNotFound_forUnknownId() throws Exception {
        mockMvc.perform(get("/api/preprocessed-texts/999999"))
               .andExpect(status().isNotFound());
    }
}
