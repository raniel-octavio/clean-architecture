package com.cleanarchitecture.gateway.config;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import com.cleanarchitecture.gateway.dto.ClienteDTO;

@Path("/clientes")
@RegisterRestClient(configKey = "clientes")
public interface ClienteService {
    @GET
    @Path("/{id}")
    ClienteDTO getCliente(@PathParam("id") Long id);
}
