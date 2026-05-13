package com.system.bibliotec.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.system.bibliotec.model.Livro;
import com.system.bibliotec.service.operacoes.IOperacaoLivro;

@Service
public class LivroService {


    private final IOperacaoLivro operacao;


    @Autowired
    public LivroService(IOperacaoLivro operacao) {

        this.operacao = operacao;
    }


    public Livro save(Livro livro) {

        return operacao.save(livro);

    }

    public Livro updateLivro(Long id, Livro livro) {

        return operacao.updateLivro(id, livro);
    }

    public void updatePropertyIsbn13Livro(Long id, String isbn13) {
        operacao.updatePropertyIsbn13Livro(id, isbn13);

    }

    public void deleteLivro(Long id) {
        operacao.deleteLivro(id);

    }

    public Livro findByIdLivro(Long id) {
        return operacao.findByIdLivro(id);
    }


}
