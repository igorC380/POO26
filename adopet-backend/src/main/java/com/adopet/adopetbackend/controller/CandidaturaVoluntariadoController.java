package com.adopet.adopetbackend.controller;

import com.adopet.adopetbackend.dto.CandidaturaVoluntariadoRequestDTO;
import com.adopet.adopetbackend.dto.CandidaturaVoluntariadoResponseDTO;
import com.adopet.adopetbackend.service.CandidaturaVoluntariadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voluntarios")
@RequiredArgsConstructor
public class CandidaturaVoluntariadoController {
    private final CandidaturaVoluntariadoService service;

    @PostMapping
    @PreAuthorize("hasRole('VOLUNTARIO')")
    public ResponseEntity<CandidaturaVoluntariadoResponseDTO> candidatar(@Valid @RequestBody CandidaturaVoluntariadoRequestDTO dto) {
        return ResponseEntity.ok(service.candidatar(dto));
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<CandidaturaVoluntariadoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }
}
