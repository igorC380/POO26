package com.adopet.adopetbackend.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record CandidaturaVoluntariadoRequestDTO(
    @NotNull UUID adotanteId,
    String disponibilidade,
    String habilidades,
    Boolean possuiTransporte,
    Boolean ajudaPresencial,
    Boolean ajudaLarTemporario,
    Boolean ajudaRedesSociais,
    Boolean ajudaTransporteAnimal
) {}
