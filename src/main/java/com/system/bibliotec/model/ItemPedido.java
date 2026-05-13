package com.system.bibliotec.model;

import com.system.bibliotec.model.enums.TipoOperacao;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Getter
@Setter
@ToString(exclude = {"locacao", "reserva"})
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "itens_pedido")
public class ItemPedido extends AbstractAuditingEntity {

    private static final long serialVersionUID = 1L;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_exemplar", nullable = false)
    private ExemplarLivro exemplar;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_operacao", length = 20, nullable = false)
    private TipoOperacao tipoOperacao;

    @NotNull
    @Size(max = 200)
    @Column(name = "livro_snapshot_nome", length = 200, nullable = false)
    private String livroSnapshotNome;

    @Size(max = 30)
    @Column(name = "livro_snapshot_isbn", length = 30)
    private String livroSnapshotIsbn;

    @NotNull
    @Column(name = "valor_unitario_cobrado", precision = 10, scale = 2, nullable = false)
    private BigDecimal valorUnitarioCobrado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_locacao")
    private Locacoes locacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reserva")
    private Reservas reserva;

    public static ItemPedido snapshotDeLocacao(ExemplarLivro exemplar, Locacoes locacao) {
        ItemPedido item = new ItemPedido();
        item.setExemplar(exemplar);
        item.setLocacao(locacao);
        item.setTipoOperacao(TipoOperacao.LOCACAO);
        item.copiarDadosLivro(exemplar.getLivro());
        return item;
    }

    public static ItemPedido snapshotDeReserva(ExemplarLivro exemplar, Reservas reserva) {
        ItemPedido item = new ItemPedido();
        item.setExemplar(exemplar);
        item.setReserva(reserva);
        item.setTipoOperacao(TipoOperacao.RESERVA);
        item.copiarDadosLivro(exemplar.getLivro());
        return item;
    }

    private void copiarDadosLivro(Livro livro) {
        this.livroSnapshotNome = livro.getNome();
        this.livroSnapshotIsbn = livro.getIsbn13();
        this.valorUnitarioCobrado = livro.getValorUnitario();
    }

}
