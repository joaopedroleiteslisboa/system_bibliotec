package com.system.bibliotec.service.validation;

import com.system.bibliotec.model.Livro;

/**
 * Contrato de Validação da Entidade/Modelo Livro {@link Livro}.
 */

public interface IValidaLivro {

    void validaLivro(Livro livro);

    void validaLivro(Long id);

    void validaDisponibilidadeExemplar(Long idLivro);

}
