package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.UsuarioRequestDTO;
import com.adopet.adopetbackend.dto.UsuarioResponseDTO;
import com.adopet.adopetbackend.model.Usuario;
import com.adopet.adopetbackend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repository;

    @Transactional
    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto) {
        if (repository.findByUsername(dto.username()).isPresent()) {
            throw new RuntimeException("Username já cadastrado");
        }
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.username());
        usuario.setEmail(dto.email());
        usuario.setPasswordHash(dto.passwordHash());
        usuario.setPerfil(dto.perfil());
        usuario = repository.save(usuario);
        return toResponseDTO(usuario);
    }

    public List<UsuarioResponseDTO> listarTodos() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    public UsuarioResponseDTO buscarPorId(UUID id) {
        Usuario usuario = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return toResponseDTO(usuario);
    }

    private UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getUsername(),
            usuario.getEmail(),
            usuario.getPerfil(),
            usuario.getCreatedAt()
        );
    }
}
