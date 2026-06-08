package com.adopet.adopetbackend.repository;

import com.adopet.adopetbackend.model.PerfilAdotante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PerfilAdotanteRepository extends JpaRepository<PerfilAdotante, UUID> {
}
