package com.system.bibliotec.model;

import com.system.bibliotec.model.enums.TipoOperacao;
import java.math.BigDecimal;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ItemPedido.class)
public abstract class ItemPedido_ extends com.system.bibliotec.model.AbstractAuditingEntity_ {

	public static volatile SingularAttribute<ItemPedido, String> livroSnapshotNome;
	public static volatile SingularAttribute<ItemPedido, String> livroSnapshotIsbn;
	public static volatile SingularAttribute<ItemPedido, ExemplarLivro> exemplar;
	public static volatile SingularAttribute<ItemPedido, BigDecimal> valorUnitarioCobrado;
	public static volatile SingularAttribute<ItemPedido, Locacoes> locacao;
	public static volatile SingularAttribute<ItemPedido, TipoOperacao> tipoOperacao;
	public static volatile SingularAttribute<ItemPedido, Reservas> reserva;

	public static final String LIVRO_SNAPSHOT_NOME = "livroSnapshotNome";
	public static final String LIVRO_SNAPSHOT_ISBN = "livroSnapshotIsbn";
	public static final String EXEMPLAR = "exemplar";
	public static final String VALOR_UNITARIO_COBRADO = "valorUnitarioCobrado";
	public static final String LOCACAO = "locacao";
	public static final String TIPO_OPERACAO = "tipoOperacao";
	public static final String RESERVA = "reserva";

}

