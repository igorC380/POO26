package com.adopet.adopetbackend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransacaoFinanceiraResponseDTO(
    UUID id,
    UUID usuarioId,
    String descricao,
    BigDecimal valor,
    String tipo,
    String categoria,
    LocalDate dataTransacao,
    LocalDateTime createdAt
) {}
