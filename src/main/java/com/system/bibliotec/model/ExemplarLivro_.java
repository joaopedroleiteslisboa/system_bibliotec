package com.system.bibliotec.model;

import com.system.bibliotec.model.enums.StatusExemplar;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ExemplarLivro.class)
public abstract class ExemplarLivro_ extends com.system.bibliotec.model.AbstractAuditingEntity_ {

	public static volatile SingularAttribute<ExemplarLivro, StatusExemplar> statusExemplar;
	public static volatile SingularAttribute<ExemplarLivro, String> observacoes;
	public static volatile SingularAttribute<ExemplarLivro, String> codigoTombamento;
	public static volatile SingularAttribute<ExemplarLivro, String> condicao;
	public static volatile SingularAttribute<ExemplarLivro, Livro> livro;
	public static volatile SingularAttribute<ExemplarLivro, LocalDate> dataAquisicao;

	public static final String STATUS_EXEMPLAR = "statusExemplar";
	public static final String OBSERVACOES = "observacoes";
	public static final String CODIGO_TOMBAMENTO = "codigoTombamento";
	public static final String CONDICAO = "condicao";
	public static final String LIVRO = "livro";
	public static final String DATA_AQUISICAO = "dataAquisicao";

}

