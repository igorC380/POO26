package com.adopet.adopetbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record AnimalRequestDTO(
    @NotBlank String nome,
    @NotNull Integer idade,
    @NotBlank String especie,
    String especieCustomizada,
    @NotBlank String sexo,
    LocalDate dataResgate,
    String canil,
    String imagemUrl,
    String descricao,
    @NotNull Boolean castrado
) {}
