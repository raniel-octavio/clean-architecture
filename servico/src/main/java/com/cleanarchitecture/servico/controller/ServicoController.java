package com.cleanarchitecture.servico.controller;

import com.cleanarchitecture.servico.model.Servico;
import com.cleanarchitecture.servico.usecase.ServicoUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/servicos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServicoController {

    @Inject
    ServicoUseCase servicoUseCase;

    @GET
    @Path("/{id}")
    public Servico getServico(@PathParam("id") Long id) {
        return servicoUseCase.buscarPorId(id);
    }

    @POST
    public Servico criarServico(Servico servico) {
        return servicoUseCase.criar(servico);
    }
}
