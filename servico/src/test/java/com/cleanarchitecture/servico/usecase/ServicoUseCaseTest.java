package com.cleanarchitecture.servico.usecase;

import com.cleanarchitecture.servico.model.Servico;
import com.cleanarchitecture.servico.repository.ServicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ServicoUseCaseTest {

    @Mock
    ServicoRepository servicoRepository;

    @InjectMocks
    ServicoUseCase servicoUseCase;

    private Servico servico;

    @BeforeEach
    void setUp() {
        servico = new Servico();
        servico.id = 1L;
        servico.nome = "Corte de cabelo";
    }

    // ---------- buscarPorId ----------

    @Test
    void buscarPorId_deveRetornarServicoQuandoExiste() {
        // Arrange: simula o repository devolvendo o serviço
        when(servicoRepository.findById(1L)).thenReturn(servico);

        // Act
        Servico resultado = servicoUseCase.buscarPorId(1L);

        // Assert
        assertEquals("Corte de cabelo", resultado.nome);
        verify(servicoRepository).findById(1L);
    }

    @Test
    void buscarPorId_deveRetornarNullQuandoServicoNaoExiste() {
        when(servicoRepository.findById(999L)).thenReturn(null);

        Servico resultado = servicoUseCase.buscarPorId(999L);

        assertNull(resultado);
    }

    // ---------- criar ----------

    @Test
    void criar_devePersistirServicoERetornarOMesmoObjeto() {
        Servico novoServico = new Servico();
        novoServico.nome = "Manicure";

        Servico resultado = servicoUseCase.criar(novoServico);

        // Garante que o usecase realmente chamou o repository para salvar
        verify(servicoRepository).persist(novoServico);
        // Garante que devolveu o mesmo serviço recebido
        assertEquals("Manicure", resultado.nome);
    }
}
