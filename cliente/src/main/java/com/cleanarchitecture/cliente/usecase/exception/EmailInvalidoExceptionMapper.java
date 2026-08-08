package com.cleanarchitecture.cliente.usecase.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class EmailInvalidoExceptionMapper implements ExceptionMapper<EmailInvalidoException> {
    @Override
    public Response toResponse(EmailInvalidoException e) {
        return Response.status(400).entity(e.getMessage()).build();
    }
}
