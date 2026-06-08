package com.adopet.adopetbackend.controller;

import com.adopet.adopetbackend.dto.SolicitacaoAdocaoRequestDTO;
import com.adopet.adopetbackend.dto.SolicitacaoAdocaoResponseDTO;
import com.adopet.adopetbackend.service.SolicitacaoAdocaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/solicitacoes")
@RequiredArgsConstructor
public class SolicitacaoAdocaoController {
    private final SolicitacaoAdocaoService service;

    @PostMapping
    @PreAuthorize("hasRole('ADOTANTE')")
    public ResponseEntity<SolicitacaoAdocaoResponseDTO> solicitar(@Valid @RequestBody SolicitacaoAdocaoRequestDTO dto) {
        return ResponseEntity.ok(service.solicitarAdocao(dto));
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<SolicitacaoAdocaoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<SolicitacaoAdocaoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping("/{id}/aprovar")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<SolicitacaoAdocaoResponseDTO> aprovar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.aprovar(id));
    }

    @PostMapping("/{id}/reprovar")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<SolicitacaoAdocaoResponseDTO> reprovar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.reprovar(id));
    }
}
