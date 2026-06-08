package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.TransacaoFinanceiraRequestDTO;
import com.adopet.adopetbackend.dto.TransacaoFinanceiraResponseDTO;
import com.adopet.adopetbackend.model.TransacaoFinanceira;
import com.adopet.adopetbackend.model.Usuario;
import com.adopet.adopetbackend.repository.TransacaoFinanceiraRepository;
import com.adopet.adopetbackend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransacaoFinanceiraService {
    private final TransacaoFinanceiraRepository repository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public TransacaoFinanceiraResponseDTO registrar(TransacaoFinanceiraRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        TransacaoFinanceira transacao = new TransacaoFinanceira();
        transacao.setUsuario(usuario);
        transacao.setDescricao(dto.descricao());
        transacao.setValor(dto.valor());
        transacao.setTipo(dto.tipo());
        transacao.setCategoria(dto.categoria());
        transacao.setDataTransacao(dto.dataTransacao());
        transacao = repository.save(transacao);
        return toResponseDTO(transacao);
    }

    public List<TransacaoFinanceiraResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    public List<TransacaoFinanceiraResponseDTO> listarPorUsuario(UUID usuarioId) {
        return repository.findByUsuarioId(usuarioId).stream().map(this::toResponseDTO).toList();
    }

    private TransacaoFinanceiraResponseDTO toResponseDTO(TransacaoFinanceira t) {
        return new TransacaoFinanceiraResponseDTO(
            t.getId(),
            t.getUsuario().getId(),
            t.getDescricao(),
            t.getValor(),
            t.getTipo(),
            t.getCategoria(),
            t.getDataTransacao(),
            t.getCreatedAt()
        );
    }
}
