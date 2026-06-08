package com.adopet.adopetbackend.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record PerfilAdotanteResponseDTO(
    UUID id,
    String nomeCompleto,
    String email,
    String telefone,
    String cep,
    String endereco,
    UUID usuarioId,
    LocalDateTime createdAt
) {}
