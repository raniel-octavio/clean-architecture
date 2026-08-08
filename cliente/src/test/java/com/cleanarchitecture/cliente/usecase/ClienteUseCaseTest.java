package com.cleanarchitecture.cliente.usecase;

import com.cleanarchitecture.cliente.model.Cliente;
import com.cleanarchitecture.cliente.repository.ClienteRepository;
import com.cleanarchitecture.cliente.usecase.exception.EmailInvalidoException;
import com.cleanarchitecture.cliente.usecase.validation.EmailValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteUseCaseTest {

    @Mock
    ClienteRepository clienteRepository;

    @Mock
    EmailValidator emailValidator;

    @InjectMocks
    ClienteUseCase clienteUseCase;

    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente();
        cliente.id = 1L;
        cliente.nome = "João Silva";
        cliente.email = "joao@email.com";
    }

    // ---------- buscarPorId ----------

    @Test
    void buscarPorId_deveRetornarClienteQuandoExiste() {
        when(clienteRepository.findById(1L)).thenReturn(cliente);

        Cliente resultado = clienteUseCase.buscarPorId(1L);

        assertEquals("João Silva", resultado.nome);
        verify(clienteRepository).findById(1L);
    }

    @Test
    void buscarPorId_deveRetornarNullQuandoClienteNaoExiste() {
        when(clienteRepository.findById(999L)).thenReturn(null);

        Cliente resultado = clienteUseCase.buscarPorId(999L);

        assertNull(resultado);
    }

    // ---------- criar ----------

    @Test
    void criar_devePersistirClienteQuandoEmailForValido() {
        Cliente novoCliente = new Cliente();
        novoCliente.nome = "Maria Souza";
        novoCliente.email = "maria@email.com";

        Cliente resultado = clienteUseCase.criar(novoCliente);

        verify(emailValidator).validar("maria@email.com");
        verify(clienteRepository).persist(novoCliente);
        assertEquals("Maria Souza", resultado.nome);
    }

    @Test
    void criar_naoDevePersistirQuandoEmailValidatorLancarExcecao() {
        Cliente clienteEmailInvalido = new Cliente();
        clienteEmailInvalido.nome = "Pedro Lima";
        clienteEmailInvalido.email = "invalido";

        doThrow(new EmailInvalidoException("E-mail em formato inválido"))
            .when(emailValidator).validar("invalido");

        assertThrows(EmailInvalidoException.class, () -> {
            clienteUseCase.criar(clienteEmailInvalido);
        });

        verify(clienteRepository, never()).persist(clienteEmailInvalido);
    }
}
