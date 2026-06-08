package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.SolicitacaoAdocaoRequestDTO;
import com.adopet.adopetbackend.dto.SolicitacaoAdocaoResponseDTO;
import com.adopet.adopetbackend.model.*;
import com.adopet.adopetbackend.repository.AnimalRepository;
import com.adopet.adopetbackend.repository.PerfilAdotanteRepository;
import com.adopet.adopetbackend.repository.SolicitacaoAdocaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SolicitacaoAdocaoService {
    private final SolicitacaoAdocaoRepository repository;
    private final AnimalRepository animalRepository;
    private final PerfilAdotanteRepository perfilAdotanteRepository;

    @Transactional
    public SolicitacaoAdocaoResponseDTO solicitarAdocao(SolicitacaoAdocaoRequestDTO dto) {
        PerfilAdotante adotante = perfilAdotanteRepository.findById(dto.adotanteId())
            .orElseThrow(() -> new RuntimeException("Adotante não encontrado"));

        Animal animal = animalRepository.findById(dto.petId())
            .orElseThrow(() -> new RuntimeException("Animal não encontrado"));

        if (animal.getStatus() != StatusAnimal.DISPONIVEL) {
            throw new RuntimeException("Animal não disponível para adoção");
        }

        SolicitacaoAdocao solicitacao = new SolicitacaoAdocao();
        solicitacao.setAnimal(animal);
        solicitacao.setAdotante(adotante);
        solicitacao.setStatus(StatusSolicitacao.PENDENTE);
        solicitacao.setDetalhesAgendamento(dto.detalhesAgendamento());

        animal.setStatus(StatusAnimal.RESERVADO);
        animalRepository.save(animal);

        solicitacao = repository.save(solicitacao);
        return toResponseDTO(solicitacao);
    }

    public List<SolicitacaoAdocaoResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    public SolicitacaoAdocaoResponseDTO buscarPorId(UUID id) {
        SolicitacaoAdocao solicitacao = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        return toResponseDTO(solicitacao);
    }

    @Transactional
    public SolicitacaoAdocaoResponseDTO aprovar(UUID id) {
        SolicitacaoAdocao solicitacao = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        solicitacao.setStatus(StatusSolicitacao.APROVADA);
        solicitacao.getAnimal().setStatus(StatusAnimal.ADOTADO);
        solicitacao = repository.save(solicitacao);
        return toResponseDTO(solicitacao);
    }

    @Transactional
    public SolicitacaoAdocaoResponseDTO reprovar(UUID id) {
        SolicitacaoAdocao solicitacao = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        solicitacao.setStatus(StatusSolicitacao.REPROVADA);
        solicitacao.getAnimal().setStatus(StatusAnimal.DISPONIVEL);
        solicitacao = repository.save(solicitacao);
        return toResponseDTO(solicitacao);
    }

    private SolicitacaoAdocaoResponseDTO toResponseDTO(SolicitacaoAdocao s) {
        return new SolicitacaoAdocaoResponseDTO(
            s.getId(),
            s.getAnimal().getId(),
            s.getAdotante().getId(),
            s.getStatus(),
            s.getDataSolicitacao(),
            s.getDetalhesAgendamento(),
            s.getCreatedAt()
        );
    }
}
