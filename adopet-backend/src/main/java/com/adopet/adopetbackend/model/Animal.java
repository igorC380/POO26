package com.adopet.adopetbackend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "animais")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Animal {
    @Id
    private UUID id;

    private String nome;
    private Integer idade;
    private String especie;
    private String especieCustomizada;
    private String sexo;
    private LocalDate dataResgate;
    private String canil;
    private String imagemUrl;
    private String descricao;
    private Boolean castrado;

    @Enumerated(EnumType.STRING)
    private StatusAnimal status;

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
