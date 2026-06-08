package com.adopet.adopetbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record PerfilAdotanteRequestDTO(
    @NotNull UUID usuarioId,
    @NotBlank String nomeCompleto,
    @Email String email,
    String telefone,
    String cep,
    String endereco
) {}
