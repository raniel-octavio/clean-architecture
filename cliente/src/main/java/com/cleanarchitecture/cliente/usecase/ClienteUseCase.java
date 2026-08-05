package com.cleanarchitecture.cliente.usecase;

import com.cleanarchitecture.cliente.model.Cliente;
import com.cleanarchitecture.cliente.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteUseCase {

    @Inject
    ClienteRepository clienteRepository;

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente criar(Cliente cliente) {
        clienteRepository.persist(cliente);
        return cliente;
    }
}
