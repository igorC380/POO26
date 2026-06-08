package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.SolicitacaoAdocaoRequestDTO;
import com.adopet.adopetbackend.model.*;
import com.adopet.adopetbackend.repository.AnimalRepository;
import com.adopet.adopetbackend.repository.PerfilAdotanteRepository;
import com.adopet.adopetbackend.repository.SolicitacaoAdocaoRepository;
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
class SolicitacaoAdocaoServiceTest {

    @Mock
    private SolicitacaoAdocaoRepository repository;
    @Mock
    private AnimalRepository animalRepository;
    @Mock
    private PerfilAdotanteRepository perfilAdotanteRepository;

    private SolicitacaoAdocaoService service;

    @BeforeEach
    void setUp() {
        service = new SolicitacaoAdocaoService(repository, animalRepository, perfilAdotanteRepository);
    }

    @Test
    void solicitarAdocao_DeveCriarSolicitacao_QuandoAnimalDisponivel() {
        UUID petId = UUID.randomUUID();
        UUID adotanteId = UUID.randomUUID();

        PerfilAdotante adotante = new PerfilAdotante();
        adotante.setId(adotanteId);

        Animal animal = new Animal();
        animal.setId(petId);
        animal.setStatus(StatusAnimal.DISPONIVEL);

        SolicitacaoAdocao solicitacao = new SolicitacaoAdocao();
        solicitacao.setId(UUID.randomUUID());
        solicitacao.setAnimal(animal);
        solicitacao.setAdotante(adotante);
        solicitacao.setStatus(StatusSolicitacao.PENDENTE);

        when(perfilAdotanteRepository.findById(adotanteId)).thenReturn(Optional.of(adotante));
        when(animalRepository.findById(petId)).thenReturn(Optional.of(animal));
        when(repository.save(any(SolicitacaoAdocao.class))).thenReturn(solicitacao);

        SolicitacaoAdocaoRequestDTO dto = new SolicitacaoAdocaoRequestDTO(petId, adotanteId, null);

        var result = service.solicitarAdocao(dto);

        assertNotNull(result);
        assertEquals(StatusSolicitacao.PENDENTE, result.status());
        assertEquals(StatusAnimal.RESERVADO, animal.getStatus());
    }

    @Test
    void solicitarAdocao_DeveLancarExcecao_QuandoAnimalIndisponivel() {
        UUID petId = UUID.randomUUID();
        UUID adotanteId = UUID.randomUUID();

        PerfilAdotante adotante = new PerfilAdotante();
        adotante.setId(adotanteId);

        Animal animal = new Animal();
        animal.setId(petId);
        animal.setStatus(StatusAnimal.ADOTADO);

        when(perfilAdotanteRepository.findById(adotanteId)).thenReturn(Optional.of(adotante));
        when(animalRepository.findById(petId)).thenReturn(Optional.of(animal));

        SolicitacaoAdocaoRequestDTO dto = new SolicitacaoAdocaoRequestDTO(petId, adotanteId, null);

        assertThrows(RuntimeException.class, () -> service.solicitarAdocao(dto));
        verify(repository, never()).save(any());
    }
}
