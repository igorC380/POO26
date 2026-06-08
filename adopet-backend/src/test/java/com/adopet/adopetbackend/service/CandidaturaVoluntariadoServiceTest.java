package com.adopet.adopetbackend.service;

import com.adopet.adopetbackend.dto.CandidaturaVoluntariadoRequestDTO;
import com.adopet.adopetbackend.model.CandidaturaVoluntariado;
import com.adopet.adopetbackend.model.PerfilAdotante;
import com.adopet.adopetbackend.model.StatusCandidatura;
import com.adopet.adopetbackend.repository.CandidaturaVoluntariadoRepository;
import com.adopet.adopetbackend.repository.PerfilAdotanteRepository;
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
class CandidaturaVoluntariadoServiceTest {

    @Mock
    private CandidaturaVoluntariadoRepository repository;
    @Mock
    private PerfilAdotanteRepository perfilAdotanteRepository;

    private CandidaturaVoluntariadoService service;

    @BeforeEach
    void setUp() {
        service = new CandidaturaVoluntariadoService(repository, perfilAdotanteRepository);
    }

    @Test
    void candidatar_DeveCriarCandidatura_ComStatusEmAnalise() {
        UUID adotanteId = UUID.randomUUID();
        PerfilAdotante adotante = new PerfilAdotante();
        adotante.setId(adotanteId);

        CandidaturaVoluntariado candidatura = new CandidaturaVoluntariado();
        candidatura.setId(UUID.randomUUID());
        candidatura.setAdotante(adotante);
        candidatura.setStatus(StatusCandidatura.EM_ANALISE);

        when(perfilAdotanteRepository.findById(adotanteId)).thenReturn(Optional.of(adotante));
        when(repository.save(any(CandidaturaVoluntariado.class))).thenReturn(candidatura);

        CandidaturaVoluntariadoRequestDTO dto = new CandidaturaVoluntariadoRequestDTO(
            adotanteId, "Dias úteis", "Cuidar de animais",
            true, true, false, false, false
        );

        var result = service.candidatar(dto);

        assertNotNull(result);
        assertEquals(StatusCandidatura.EM_ANALISE, result.status());
        assertEquals(adotanteId, result.adotanteId());
    }
}
