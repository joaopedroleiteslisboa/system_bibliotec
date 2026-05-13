package com.system.bibliotec.service.vm;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.system.bibliotec.model.ItemPedido;
import com.system.bibliotec.model.Livro;
import com.system.bibliotec.model.Locacoes;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter                                 /* View Model*/
public class LocacaoVM {


    private Long codigo;
    private String statusLocacao;
    private String quantidadeDeRenovacao;
    private String horaLocacao;
    private String dataLocacao;
    private String dataTerminoLocacao;
    private String titularLocacao;
    private String livro;
    private String codigoTombamento;
    private List<String> autor;
    private String observacoesEntrega;


    public LocacaoVM(Locacoes entidade) {
        this.codigo = entidade.getId();
        this.statusLocacao = entidade.getStatus().toString();
        this.quantidadeDeRenovacao = String.valueOf(entidade.getQuantidadeDeRenovacao());
        this.horaLocacao = entidade.getHoraLocacao().toString();
        this.dataLocacao = entidade.getDataLocacao().toString();
        this.dataTerminoLocacao = entidade.getDataPrevisaoTermino().toString();
        this.titularLocacao = entidade.getUsuario().getNome();
        this.observacoesEntrega = entidade.getObservacoesEntrega();

        ItemPedido primeiroItem = (entidade.getItens() != null && !entidade.getItens().isEmpty())
                ? entidade.getItens().get(0) : null;

        if (primeiroItem != null) {
            this.codigoTombamento = primeiroItem.getExemplar().getCodigoTombamento();
            Livro livroAtual = primeiroItem.getExemplar().getLivro();
            this.livro = livroAtual.getNome();
            this.autor = livroAtual.getAutores().stream().map(a -> a.getNome()).collect(Collectors.toList());
        } else {
            this.livro = "";
            this.autor = Collections.emptyList();
        }
    }


}
