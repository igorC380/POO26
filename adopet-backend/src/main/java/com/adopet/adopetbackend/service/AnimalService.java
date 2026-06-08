package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.AnimalRequestDTO;
import com.adopet.adopetbackend.dto.AnimalResponseDTO;
import com.adopet.adopetbackend.model.Animal;
import com.adopet.adopetbackend.model.StatusAnimal;
import com.adopet.adopetbackend.repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AnimalService {
    private final AnimalRepository repository;

    @Transactional
    public AnimalResponseDTO cadastrarAnimal(AnimalRequestDTO dto) {
        Animal animal = new Animal();
        animal.setNome(dto.nome());
        animal.setIdade(dto.idade());
        animal.setEspecie(dto.especie());
        animal.setEspecieCustomizada(dto.especieCustomizada());
        animal.setSexo(dto.sexo());
        animal.setDataResgate(dto.dataResgate());
        animal.setCanil(dto.canil());
        animal.setImagemUrl(dto.imagemUrl());
        animal.setDescricao(dto.descricao());
        animal.setCastrado(dto.castrado());
        animal.setStatus(StatusAnimal.DISPONIVEL);
        animal = repository.save(animal);
        return toResponseDTO(animal);
    }

    public List<AnimalResponseDTO> listarTodos() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    public List<AnimalResponseDTO> listarPublicos() {
        return repository.findByStatus(StatusAnimal.DISPONIVEL)
            .stream().map(this::toResponseDTO).toList();
    }

    public AnimalResponseDTO buscarPorId(UUID id) {
        Animal animal = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Animal não encontrado"));
        return toResponseDTO(animal);
    }

    public AnimalResponseDTO buscarPublicoPorId(UUID id) {
        Animal animal = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Animal não encontrado"));
        if (animal.getStatus() != StatusAnimal.DISPONIVEL) {
            throw new RuntimeException("Animal não disponível");
        }
        return toResponseDTO(animal);
    }

    public List<AnimalResponseDTO> search(String nome, String especie, StatusAnimal status) {
        return repository
            .findByNomeContainingIgnoreCaseAndEspecieContainingIgnoreCaseAndStatus(
                nome != null ? nome : "",
                especie != null ? especie : "",
                status != null ? status : StatusAnimal.DISPONIVEL)
            .stream().map(this::toResponseDTO).toList();
    }

    @Transactional
    public AnimalResponseDTO atualizarAnimal(UUID id, AnimalRequestDTO dto) {
        Animal animal = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Animal não encontrado"));
        animal.setNome(dto.nome());
        animal.setIdade(dto.idade());
        animal.setEspecie(dto.especie());
        animal.setEspecieCustomizada(dto.especieCustomizada());
        animal.setSexo(dto.sexo());
        animal.setDataResgate(dto.dataResgate());
        animal.setCanil(dto.canil());
        animal.setImagemUrl(dto.imagemUrl());
        animal.setDescricao(dto.descricao());
        animal.setCastrado(dto.castrado());
        animal = repository.save(animal);
        return toResponseDTO(animal);
    }

    @Transactional
    public void atualizarStatus(UUID id, StatusAnimal novoStatus) {
        Animal animal = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Animal não encontrado"));
        animal.setStatus(novoStatus);
        repository.save(animal);
    }

    @Transactional
    public void deletarAnimal(UUID id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Animal não encontrado");
        }
        repository.deleteById(id);
    }

    private AnimalResponseDTO toResponseDTO(Animal animal) {
        return new AnimalResponseDTO(
            animal.getId(),
            animal.getNome(),
            animal.getIdade(),
            animal.getEspecie(),
            animal.getEspecieCustomizada(),
            animal.getSexo(),
            animal.getDataResgate(),
            animal.getCanil(),
            animal.getImagemUrl(),
            animal.getDescricao(),
            animal.getCastrado(),
            animal.getStatus(),
            animal.getCreatedAt()
        );
    }
}
