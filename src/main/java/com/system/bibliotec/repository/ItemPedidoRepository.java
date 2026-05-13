package com.system.bibliotec.repository;

import com.system.bibliotec.model.ItemPedido;
import com.system.bibliotec.model.enums.TipoOperacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    List<ItemPedido> findAllByLocacaoId(Long idLocacao);

    List<ItemPedido> findAllByReservaId(Long idReserva);

    List<ItemPedido> findAllByExemplarId(Long idExemplar);

    List<ItemPedido> findAllByTipoOperacaoAndExemplarLivroId(TipoOperacao tipo, Long idLivro);

}
