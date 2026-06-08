package com.adopet.adopetbackend.controller;

import com.adopet.adopetbackend.dto.PerfilAdotanteRequestDTO;
import com.adopet.adopetbackend.dto.PerfilAdotanteResponseDTO;
import com.adopet.adopetbackend.service.PerfilAdotanteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/adotantes")
@RequiredArgsConstructor
public class PerfilAdotanteController {
    private final PerfilAdotanteService service;

    @PostMapping
    @PreAuthorize("hasRole('ADOTANTE')")
    public ResponseEntity<PerfilAdotanteResponseDTO> criar(@Valid @RequestBody PerfilAdotanteRequestDTO dto) {
        return ResponseEntity.ok(service.criarPerfil(dto));
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<PerfilAdotanteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<PerfilAdotanteResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADOTANTE')")
    public ResponseEntity<PerfilAdotanteResponseDTO> atualizar(@PathVariable UUID id,
                                                               @Valid @RequestBody PerfilAdotanteRequestDTO dto) {
        return ResponseEntity.ok(service.atualizarPerfil(id, dto));
    }
}
