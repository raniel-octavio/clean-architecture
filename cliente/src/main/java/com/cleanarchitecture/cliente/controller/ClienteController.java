package com.cleanarchitecture.cliente.controller;

import com.cleanarchitecture.cliente.model.Cliente;
import com.cleanarchitecture.cliente.usecase.ClienteUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteController {

    @Inject
    ClienteUseCase clienteUseCase;

    @GET
    @Path("/{id}")
    public Cliente getCliente(@PathParam("id") Long id) {
        return clienteUseCase.buscarPorId(id);
    }

    @POST
    public Cliente criarCliente(Cliente cliente) {
        return clienteUseCase.criar(cliente);
    }
}
