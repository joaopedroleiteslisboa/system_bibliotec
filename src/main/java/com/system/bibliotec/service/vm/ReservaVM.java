package com.system.bibliotec.service.vm;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.system.bibliotec.model.ItemPedido;
import com.system.bibliotec.model.Livro;
import com.system.bibliotec.model.Reservas;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter            /* View Model*/
public class ReservaVM {

    private String titularReserva;

    private Long codigo;

    private String statusReserva;

    private String horaReserva;

    private String dataReserva;

    private String dataLimite;

    private String livro;

    private String ed;

    private String editora;

    private String codigoTombamento;

    private List<String> autor;


    public ReservaVM(Reservas entidade) {

        this.titularReserva = entidade.getUsuario().getNome();
        this.codigo = entidade.getId();
        this.statusReserva = entidade.getStatus().toString();
        this.horaReserva = entidade.getHoraReserva().toString();
        this.dataReserva = entidade.getDataReserva().toString();
        this.dataLimite = entidade.getDataPrevisaoTermino().toString();

        ItemPedido primeiroItem = (entidade.getItens() != null && !entidade.getItens().isEmpty())
                ? entidade.getItens().get(0) : null;

        if (primeiroItem != null) {
            this.codigoTombamento = primeiroItem.getExemplar().getCodigoTombamento();
            Livro livroAtual = primeiroItem.getExemplar().getLivro();
            this.livro = livroAtual.getNome();
            this.ed = livroAtual.getEdicao();
            this.editora = livroAtual.getEditora() != null ? livroAtual.getEditora().getNome() : "";
            this.autor = livroAtual.getAutores().stream().map(a -> a.getNome()).collect(Collectors.toList());
        } else {
            this.livro = "";
            this.ed = "";
            this.editora = "";
            this.autor = Collections.emptyList();
        }
    }

}
