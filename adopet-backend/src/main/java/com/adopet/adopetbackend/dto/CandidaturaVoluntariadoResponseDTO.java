package com.adopet.adopetbackend.dto;

import com.adopet.adopetbackend.model.StatusCandidatura;
import java.time.LocalDateTime;
import java.util.UUID;

public record CandidaturaVoluntariadoResponseDTO(
    UUID id,
    UUID adotanteId,
    StatusCandidatura status,
    LocalDateTime createdAt
) {}
