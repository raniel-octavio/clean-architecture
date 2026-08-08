package com.cleanarchitecture.cliente.usecase;

import com.cleanarchitecture.cliente.model.Cliente;
import com.cleanarchitecture.cliente.repository.ClienteRepository;
import com.cleanarchitecture.cliente.usecase.validation.EmailValidator;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteUseCase {

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    EmailValidator emailValidator;

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente criar(Cliente cliente) {
        emailValidator.validar(cliente.email);
        clienteRepository.persist(cliente);
        return cliente;
    }

    // Próximas ações seguem o mesmo padrão: validar (se houver regra) e delegar ao repository.
    //
    // public void deletar(Long id) {
    //     clienteRepository.deleteById(id);
    // }
    //
    // public Cliente atualizar(Long id, Cliente cliente) {
    //     emailValidator.validar(cliente.email);
    //     clienteRepository.update(id, cliente);
    //     return cliente;
    // }
}
