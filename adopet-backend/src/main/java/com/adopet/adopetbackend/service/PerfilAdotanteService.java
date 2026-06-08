package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.PerfilAdotanteRequestDTO;
import com.adopet.adopetbackend.dto.PerfilAdotanteResponseDTO;
import com.adopet.adopetbackend.model.PerfilAdotante;
import com.adopet.adopetbackend.model.Usuario;
import com.adopet.adopetbackend.repository.PerfilAdotanteRepository;
import com.adopet.adopetbackend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PerfilAdotanteService {
    private final PerfilAdotanteRepository repository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public PerfilAdotanteResponseDTO criarPerfil(PerfilAdotanteRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        PerfilAdotante perfil = new PerfilAdotante();
        perfil.setNomeCompleto(dto.nomeCompleto());
        perfil.setEmail(dto.email());
        perfil.setTelefone(dto.telefone());
        perfil.setCep(dto.cep());
        perfil.setEndereco(dto.endereco());
        perfil.setUsuario(usuario);
        perfil = repository.save(perfil);
        return toResponseDTO(perfil);
    }

    public List<PerfilAdotanteResponseDTO> listarTodos() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    public PerfilAdotanteResponseDTO buscarPorId(UUID id) {
        PerfilAdotante perfil = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Perfil adotante não encontrado"));
        return toResponseDTO(perfil);
    }

    @Transactional
    public PerfilAdotanteResponseDTO atualizarPerfil(UUID id, PerfilAdotanteRequestDTO dto) {
        PerfilAdotante perfil = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Perfil adotante não encontrado"));
        perfil.setNomeCompleto(dto.nomeCompleto());
        perfil.setEmail(dto.email());
        perfil.setTelefone(dto.telefone());
        perfil.setCep(dto.cep());
        perfil.setEndereco(dto.endereco());
        perfil = repository.save(perfil);
        return toResponseDTO(perfil);
    }

    private PerfilAdotanteResponseDTO toResponseDTO(PerfilAdotante perfil) {
        return new PerfilAdotanteResponseDTO(
            perfil.getId(),
            perfil.getNomeCompleto(),
            perfil.getEmail(),
            perfil.getTelefone(),
            perfil.getCep(),
            perfil.getEndereco(),
            perfil.getUsuario().getId(),
            perfil.getCreatedAt()
        );
    }
}
