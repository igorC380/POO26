package com.adopet.adopetbackend.controller;

import com.adopet.adopetbackend.dto.TransacaoFinanceiraRequestDTO;
import com.adopet.adopetbackend.dto.TransacaoFinanceiraResponseDTO;
import com.adopet.adopetbackend.service.TransacaoFinanceiraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/financeiro")
@RequiredArgsConstructor
public class TransacaoFinanceiraController {
    private final TransacaoFinanceiraService service;

    @PostMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<TransacaoFinanceiraResponseDTO> registrar(@Valid @RequestBody TransacaoFinanceiraRequestDTO dto) {
        return ResponseEntity.ok(service.registrar(dto));
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<TransacaoFinanceiraResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/usuario/{usuarioId}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<TransacaoFinanceiraResponseDTO>> listarPorUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(service.listarPorUsuario(usuarioId));
    }
}
