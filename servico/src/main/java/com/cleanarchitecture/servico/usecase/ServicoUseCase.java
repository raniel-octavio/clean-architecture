package com.cleanarchitecture.servico.usecase;
import com.cleanarchitecture.servico.model.Servico;
import com.cleanarchitecture.servico.repository.ServicoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ServicoUseCase {

    @Inject
    ServicoRepository servicoRepository;

    public Servico buscarPorId(Long id) {
        return servicoRepository.findById(id);
    }

    public Servico criar(Servico servico) {
        servicoRepository.persist(servico);
        return servico;
    }
}
