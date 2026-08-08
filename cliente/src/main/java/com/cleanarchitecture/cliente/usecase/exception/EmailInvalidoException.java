package com.cleanarchitecture.cliente.usecase.exception;

public class EmailInvalidoException extends RuntimeException {

    public EmailInvalidoException(String message) {
        super(message);
    }
}
