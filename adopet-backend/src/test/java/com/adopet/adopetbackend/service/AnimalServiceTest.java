package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.AnimalRequestDTO;
import com.adopet.adopetbackend.dto.AnimalResponseDTO;
import com.adopet.adopetbackend.model.Animal;
import com.adopet.adopetbackend.model.StatusAnimal;
import com.adopet.adopetbackend.repository.AnimalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AnimalServiceTest {

    @Mock
    private AnimalRepository repository;

    private AnimalService service;

    @BeforeEach
    void setUp() {
        service = new AnimalService(repository);
    }

    @Test
    void cadastrarAnimal_DeveRetornarResponseDTO() {
        AnimalRequestDTO dto = new AnimalRequestDTO(
            "Rex", 3, "Cachorro", null, "Macho",
            null, "Canil A", null, "Cão amigável", true
        );
        Animal animal = new Animal();
        animal.setId(UUID.randomUUID());
        animal.setNome("Rex");
        animal.setStatus(StatusAnimal.DISPONIVEL);

        when(repository.save(any(Animal.class))).thenReturn(animal);

        AnimalResponseDTO result = service.cadastrarAnimal(dto);

        assertNotNull(result);
        assertEquals("Rex", result.nome());
        assertEquals(StatusAnimal.DISPONIVEL, result.status());
        verify(repository).save(any(Animal.class));
    }

    @Test
    void buscarPorId_DeveLancarExcecao_QuandoNaoEncontrado() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.buscarPorId(id));
    }

    @Test
    void atualizarStatus_DeveAlterarStatus() {
        UUID id = UUID.randomUUID();
        Animal animal = new Animal();
        animal.setId(id);
        animal.setStatus(StatusAnimal.DISPONIVEL);

        when(repository.findById(id)).thenReturn(Optional.of(animal));
        when(repository.save(any(Animal.class))).thenReturn(animal);

        service.atualizarStatus(id, StatusAnimal.ADOTADO);

        assertEquals(StatusAnimal.ADOTADO, animal.getStatus());
        verify(repository).save(animal);
    }

    @Test
    void deletarAnimal_DeveChamarRepository() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(true);

        service.deletarAnimal(id);

        verify(repository).deleteById(id);
    }

    @Test
    void deletarAnimal_DeveLancarExcecao_QuandoNaoEncontrado() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> service.deletarAnimal(id));
    }
}
