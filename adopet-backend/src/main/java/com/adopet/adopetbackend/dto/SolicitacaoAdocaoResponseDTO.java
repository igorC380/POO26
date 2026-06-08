package com.adopet.adopetbackend.dto;

import com.adopet.adopetbackend.model.StatusSolicitacao;
import java.time.LocalDateTime;
import java.util.UUID;

public record SolicitacaoAdocaoResponseDTO(
    UUID id,
    UUID petId,
    UUID adotanteId,
    StatusSolicitacao status,
    LocalDateTime dataSolicitacao,
    String detalhesAgendamento,
    LocalDateTime createdAt
) {}
