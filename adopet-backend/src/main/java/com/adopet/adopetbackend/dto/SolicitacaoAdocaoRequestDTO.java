package com.adopet.adopetbackend.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record SolicitacaoAdocaoRequestDTO(
    @NotNull UUID petId,
    @NotNull UUID adotanteId,
    String detalhesAgendamento
) {}
