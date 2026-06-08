package com.adopet.adopetbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record TransacaoFinanceiraRequestDTO(
    @NotNull UUID usuarioId,
    @NotBlank String descricao,
    @NotNull @Positive BigDecimal valor,
    @NotBlank String tipo,
    @NotBlank String categoria,
    @NotNull LocalDate dataTransacao
) {}
