package com.cleanarchitecture.cliente.usecase.validation;

import com.cleanarchitecture.cliente.usecase.exception.EmailInvalidoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailValidatorTest {

    private final EmailValidator emailValidator = new EmailValidator();

    @Test
    void validar_deveLancarExcecaoQuandoEmailForNulo() {
        assertThrows(EmailInvalidoException.class, () -> emailValidator.validar(null));
    }

    @Test
    void validar_deveLancarExcecaoQuandoEmailForVazio() {
        assertThrows(EmailInvalidoException.class, () -> emailValidator.validar("   "));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "sememroba.com",
        "usuario@semponto",
        "@semusuario.com",
        "usuario@.com",
        "usuario com espaco@email.com"
    })
    void validar_deveLancarExcecaoQuandoFormatoForInvalido(String emailInvalido) {
        assertThrows(EmailInvalidoException.class, () -> emailValidator.validar(emailInvalido));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "joao@email.com",
        "joao.silva@empresa.com.br",
        "joao+trabalho@email.com",
        "joao_silva@email-corp.com"
    })
    void validar_naoDeveLancarExcecaoQuandoEmailForValido(String emailValido) {
        assertDoesNotThrow(() -> emailValidator.validar(emailValido));
    }
}
