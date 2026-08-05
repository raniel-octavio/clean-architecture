package com.cleanarchitecture.gateway.resource;

import com.cleanarchitecture.gateway.config.ClienteService;
import com.cleanarchitecture.gateway.dto.ClienteDTO;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/api/clientes")
public class ClienteResource {

    @Inject
    @RestClient
    ClienteService clienteService;

    @GET
    @Path("/{id}")
    public ClienteDTO getCliente(@PathParam("id") Long id) {
        return clienteService.getCliente(id);
    }
}
