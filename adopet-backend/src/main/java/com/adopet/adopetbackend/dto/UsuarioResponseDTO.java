package com.adopet.adopetbackend.dto;

import com.adopet.adopetbackend.model.Perfil;
import java.time.LocalDateTime;
import java.util.UUID;

public record UsuarioResponseDTO(
    UUID id,
    String username,
    String email,
    Perfil perfil,
    LocalDateTime createdAt
) {}
