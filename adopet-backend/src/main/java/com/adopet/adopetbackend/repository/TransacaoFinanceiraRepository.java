package com.adopet.adopetbackend.repository;

import com.adopet.adopetbackend.model.TransacaoFinanceira;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface TransacaoFinanceiraRepository extends JpaRepository<TransacaoFinanceira, UUID> {
    List<TransacaoFinanceira> findByUsuarioId(UUID usuarioId);
}
