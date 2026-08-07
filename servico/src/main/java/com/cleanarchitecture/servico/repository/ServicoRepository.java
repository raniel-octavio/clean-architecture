package com.cleanarchitecture.cliente.repository;

import com.cleanarchitecture.cliente.model.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ServicoRepository implements PanacheRepository<Servico> {
    public Servico findByCategoria(String categoria) {
        return find("categoria", categoria).firstResult();
    }
}
