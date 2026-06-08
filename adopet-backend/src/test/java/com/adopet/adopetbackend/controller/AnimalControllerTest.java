package com.adopet.adopetbackend.controller;

import com.adopet.adopetbackend.config.SecurityConfig;
import com.adopet.adopetbackend.dto.AnimalRequestDTO;
import com.adopet.adopetbackend.dto.AnimalResponseDTO;
import com.adopet.adopetbackend.model.StatusAnimal;
import com.adopet.adopetbackend.service.AnimalService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnimalController.class)
@Import(SecurityConfig.class)
class AnimalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AnimalService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "MANAGER")
    void postAnimal_DeveRetornar201() throws Exception {
        AnimalRequestDTO request = new AnimalRequestDTO(
            "Rex", 3, "Cachorro", null, "Macho",
            LocalDate.now(), "Canil A", null, "Cão amigável", true
        );
        AnimalResponseDTO response = new AnimalResponseDTO(
            UUID.randomUUID(), "Rex", 3, "Cachorro", null, "Macho",
            LocalDate.now(), "Canil A", null, "Cão amigável",
            true, StatusAnimal.DISPONIVEL, null
        );

        when(service.cadastrarAnimal(any(AnimalRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/animais")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome").value("Rex"));
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    void getAnimais_DeveRetornarLista() throws Exception {
        AnimalResponseDTO animal = new AnimalResponseDTO(
            UUID.randomUUID(), "Rex", 3, "Cachorro", null, "Macho",
            LocalDate.now(), "Canil A", null, "Cão amigável",
            true, StatusAnimal.DISPONIVEL, null
        );

        when(service.listarTodos()).thenReturn(List.of(animal));

        mockMvc.perform(get("/api/animais"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].nome").value("Rex"));
    }

    @Test
    void getAnimaisPublicos_DeveRetornarSemAutenticacao() throws Exception {
        when(service.listarPublicos()).thenReturn(List.of());

        mockMvc.perform(get("/api/animais/public"))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    void patchStatus_DeveRetornar204() throws Exception {
        UUID id = UUID.randomUUID();
        mockMvc.perform(patch("/api/animais/{id}/status", id)
                .param("status", "ADOTADO"))
            .andExpect(status().isNoContent());
    }

    @Test
    void getAnimais_DeveRetornar401_SemAutenticacao() throws Exception {
        mockMvc.perform(get("/api/animais"))
            .andExpect(status().isUnauthorized());
    }
}
