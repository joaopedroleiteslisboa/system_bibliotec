package com.system.bibliotec.service;

import com.system.bibliotec.exception.EstoqueInsuficienteException;
import com.system.bibliotec.exception.LivroInvalidoOuInexistenteException;
import com.system.bibliotec.model.ExemplarLivro;
import com.system.bibliotec.model.enums.StatusExemplar;
import com.system.bibliotec.repository.ExemplarLivroRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class ExemplarLivroService {

    private final ExemplarLivroRepository repository;

    @Autowired
    public ExemplarLivroService(ExemplarLivroRepository repository) {
        this.repository = repository;
    }

    public ExemplarLivro findById(Long idExemplar) {
        return repository.findById(idExemplar)
                .orElseThrow(() -> new LivroInvalidoOuInexistenteException(
                        "Exemplar não localizado em sua Base de dados. ID=" + idExemplar));
    }

    public long countDisponiveis(Long idLivro) {
        return repository.countByLivroAndStatus(idLivro, StatusExemplar.DISPONIVEL);
    }

    @Transactional
    public ExemplarLivro reservarPrimeiroDisponivel(Long idLivro) {
        ExemplarLivro exemplar = pegarPrimeiroDisponivel(idLivro);
        exemplar.setStatusExemplar(StatusExemplar.RESERVADO);
        log.info("Exemplar {} marcado como RESERVADO para livro {}", exemplar.getCodigoTombamento(), idLivro);
        return repository.save(exemplar);
    }

    @Transactional
    public ExemplarLivro locarPrimeiroDisponivel(Long idLivro) {
        ExemplarLivro exemplar = pegarPrimeiroDisponivel(idLivro);
        exemplar.setStatusExemplar(StatusExemplar.LOCADO);
        log.info("Exemplar {} marcado como LOCADO para livro {}", exemplar.getCodigoTombamento(), idLivro);
        return repository.save(exemplar);
    }

    @Transactional
    public ExemplarLivro transicionarParaLocado(ExemplarLivro exemplar) {
        exemplar.setStatusExemplar(StatusExemplar.LOCADO);
        log.info("Exemplar {} transicionado para LOCADO", exemplar.getCodigoTombamento());
        return repository.save(exemplar);
    }

    @Transactional
    public ExemplarLivro marcarComoDisponivel(ExemplarLivro exemplar) {
        exemplar.setStatusExemplar(StatusExemplar.DISPONIVEL);
        log.info("Exemplar {} marcado como DISPONIVEL", exemplar.getCodigoTombamento());
        return repository.save(exemplar);
    }

    @Transactional
    public ExemplarLivro marcarComoDisponivel(Long idExemplar) {
        return marcarComoDisponivel(findById(idExemplar));
    }

    private ExemplarLivro pegarPrimeiroDisponivel(Long idLivro) {
        return repository.findFirstByLivroIdAndStatusExemplar(idLivro, StatusExemplar.DISPONIVEL)
                .orElseThrow(() -> new EstoqueInsuficienteException(
                        "Sem exemplares disponíveis para o livro de ID=" + idLivro
                                + ". Operação não realizada."));
    }

}
