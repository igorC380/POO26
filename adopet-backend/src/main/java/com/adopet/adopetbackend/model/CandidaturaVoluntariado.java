package com.adopet.adopetbackend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "candidaturas_voluntariado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidaturaVoluntariado {
    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adotante_id")
    private PerfilAdotante adotante;

    private String disponibilidade;
    private String habilidades;
    private Boolean possuiTransporte;
    private Boolean ajudaPresencial;
    private Boolean ajudaLarTemporario;
    private Boolean ajudaRedesSociais;
    private Boolean ajudaTransporteAnimal;

    @Enumerated(EnumType.STRING)
    private StatusCandidatura status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (id == null) id = UUID.randomUUID();
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
