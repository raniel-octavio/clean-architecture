package com.cleanarchitecture.cliente.usecase.validation;

import com.cleanarchitecture.cliente.usecase.exception.EmailInvalidoException;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.regex.Pattern;

/**
 * Regra de negócio: define o que é um e-mail válido no domínio de Cliente.
 * Reutilizável por qualquer ação do ClienteUseCase que precise validar e-mail.
 */
@ApplicationScoped
public class EmailValidator {

    // Formato: algo@algo.algo, aceitando múltiplos níveis de domínio (ex: .com.br, .co.uk)
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[a-zA-Z]{2,}$");

    public void validar(String email) {
        if (email == null || email.isBlank()) {
            throw new EmailInvalidoException("E-mail é obrigatório");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new EmailInvalidoException("E-mail em formato inválido: " + email);
        }
    }
}
