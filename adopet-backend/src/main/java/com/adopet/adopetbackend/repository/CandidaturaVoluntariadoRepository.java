package com.adopet.adopetbackend.repository;

import com.adopet.adopetbackend.model.CandidaturaVoluntariado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CandidaturaVoluntariadoRepository extends JpaRepository<CandidaturaVoluntariado, UUID> {
}
