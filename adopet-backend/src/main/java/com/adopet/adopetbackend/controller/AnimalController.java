package com.adopet.adopetbackend.controller;

import com.adopet.adopetbackend.dto.AnimalRequestDTO;
import com.adopet.adopetbackend.dto.AnimalResponseDTO;
import com.adopet.adopetbackend.model.StatusAnimal;
import com.adopet.adopetbackend.service.AnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/animais")
@RequiredArgsConstructor
public class AnimalController {
    private final AnimalService service;

    @PostMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<AnimalResponseDTO> cadastrar(@Valid @RequestBody AnimalRequestDTO dto) {
        return ResponseEntity.ok(service.cadastrarAnimal(dto));
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<AnimalResponseDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/public")
    public ResponseEntity<List<AnimalResponseDTO>> listarPublicos() {
        return ResponseEntity.ok(service.listarPublicos());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<AnimalResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/public/{id}")
    public ResponseEntity<AnimalResponseDTO> buscarPublicoPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPublicoPorId(id));
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<AnimalResponseDTO>> search(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String especie,
            @RequestParam(required = false) StatusAnimal status) {
        return ResponseEntity.ok(service.search(nome, especie, status));
    }

    @GetMapping("/public/search")
    public ResponseEntity<List<AnimalResponseDTO>> searchPublic(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String especie) {
        return ResponseEntity.ok(service.search(nome, especie, StatusAnimal.DISPONIVEL));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<AnimalResponseDTO> atualizar(@PathVariable UUID id,
                                                       @Valid @RequestBody AnimalRequestDTO dto) {
        return ResponseEntity.ok(service.atualizarAnimal(id, dto));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Void> atualizarStatus(@PathVariable UUID id,
                                                @RequestParam StatusAnimal status) {
        service.atualizarStatus(id, status);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        service.deletarAnimal(id);
        return ResponseEntity.noContent().build();
    }
}
