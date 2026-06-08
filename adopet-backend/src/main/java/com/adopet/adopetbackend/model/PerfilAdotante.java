package com.adopet.adopetbackend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "perfis_adotantes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilAdotante {
    @Id
    private UUID id;

    private String nomeCompleto;
    private String email;
    private String telefone;
    private String cep;
    private String endereco;

    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "adotante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SolicitacaoAdocao> solicitacoes;

    @OneToMany(mappedBy = "adotante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CandidaturaVoluntariado> candidaturas;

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
