package com.system.bibliotec.service.validation;

import com.system.bibliotec.exception.EstoqueInsuficienteException;
import com.system.bibliotec.exception.LivroInvalidoOuInexistenteException;
import com.system.bibliotec.model.Livro;
import com.system.bibliotec.model.enums.StatusExemplar;
import com.system.bibliotec.repository.ExemplarLivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidaLivroImpl implements IValidaLivro {

    @Autowired
    private ExemplarLivroRepository exemplarLivroRepository;

    @Override
    public void validaLivro(Long id) {
        if (id == null) {
            throw new LivroInvalidoOuInexistenteException("Livro Invalido ou inexistente");
        }
    }

    @Override
    public void validaLivro(Livro livro) {
        validaLivro(livro.getId());
        validaDisponibilidadeExemplar(livro.getId());
    }

    @Override
    public void validaDisponibilidadeExemplar(Long idLivro) {
        long disponiveis = exemplarLivroRepository.countByLivroAndStatus(idLivro, StatusExemplar.DISPONIVEL);
        if (disponiveis <= 0) {
            throw new EstoqueInsuficienteException(
                    "Sem exemplares disponíveis para o livro. Operação não realizada.");
        }
    }

}
