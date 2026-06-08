package com.adopet.adopetbackend.dto;

import com.adopet.adopetbackend.model.Perfil;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequestDTO(
    @NotBlank String username,
    String email,
    @NotBlank String passwordHash,
    @NotNull Perfil perfil
) {}
