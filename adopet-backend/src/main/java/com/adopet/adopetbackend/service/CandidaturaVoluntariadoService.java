package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.CandidaturaVoluntariadoRequestDTO;
import com.adopet.adopetbackend.dto.CandidaturaVoluntariadoResponseDTO;
import com.adopet.adopetbackend.model.CandidaturaVoluntariado;
import com.adopet.adopetbackend.model.PerfilAdotante;
import com.adopet.adopetbackend.model.StatusCandidatura;
import com.adopet.adopetbackend.repository.CandidaturaVoluntariadoRepository;
import com.adopet.adopetbackend.repository.PerfilAdotanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CandidaturaVoluntariadoService {
    private final CandidaturaVoluntariadoRepository repository;
    private final PerfilAdotanteRepository perfilAdotanteRepository;

    @Transactional
    public CandidaturaVoluntariadoResponseDTO candidatar(CandidaturaVoluntariadoRequestDTO dto) {
        PerfilAdotante adotante = perfilAdotanteRepository.findById(dto.adotanteId())
            .orElseThrow(() -> new RuntimeException("Adotante não encontrado"));

        CandidaturaVoluntariado candidatura = new CandidaturaVoluntariado();
        candidatura.setAdotante(adotante);
        candidatura.setDisponibilidade(dto.disponibilidade());
        candidatura.setHabilidades(dto.habilidades());
        candidatura.setPossuiTransporte(dto.possuiTransporte());
        candidatura.setAjudaPresencial(dto.ajudaPresencial());
        candidatura.setAjudaLarTemporario(dto.ajudaLarTemporario());
        candidatura.setAjudaRedesSociais(dto.ajudaRedesSociais());
        candidatura.setAjudaTransporteAnimal(dto.ajudaTransporteAnimal());
        candidatura.setStatus(StatusCandidatura.EM_ANALISE);
        candidatura = repository.save(candidatura);
        return toResponseDTO(candidatura);
    }

    public List<CandidaturaVoluntariadoResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    private CandidaturaVoluntariadoResponseDTO toResponseDTO(CandidaturaVoluntariado c) {
        return new CandidaturaVoluntariadoResponseDTO(
            c.getId(),
            c.getAdotante().getId(),
            c.getStatus(),
            c.getCreatedAt()
        );
    }
}
