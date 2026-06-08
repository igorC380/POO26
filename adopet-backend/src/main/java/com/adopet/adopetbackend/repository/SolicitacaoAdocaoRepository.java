package com.adopet.adopetbackend.repository;

import com.adopet.adopetbackend.model.SolicitacaoAdocao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SolicitacaoAdocaoRepository extends JpaRepository<SolicitacaoAdocao, UUID> {
}
