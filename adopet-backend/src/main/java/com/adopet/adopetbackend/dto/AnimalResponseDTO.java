package com.adopet.adopetbackend.dto;

import com.adopet.adopetbackend.model.StatusAnimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record AnimalResponseDTO(
    UUID id,
    String nome,
    Integer idade,
    String especie,
    String especieCustomizada,
    String sexo,
    LocalDate dataResgate,
    String canil,
    String imagemUrl,
    String descricao,
    Boolean castrado,
    StatusAnimal status,
    LocalDateTime createdAt
) {}
