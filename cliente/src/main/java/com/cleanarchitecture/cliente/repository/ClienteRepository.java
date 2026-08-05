package com.cleanarchitecture.cliente.repository;

import com.cleanarchitecture.cliente.model.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClienteRepository implements PanacheRepository<Cliente> {
    public Cliente findByEmail(String email) {
        return find("email", email).firstResult();
    }
}
