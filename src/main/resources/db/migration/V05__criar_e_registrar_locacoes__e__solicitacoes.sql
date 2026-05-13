CREATE TABLE IF NOT EXISTS locacoes(

      id BIGINT  primary key AUTO_INCREMENT,
      created_by VARCHAR(70) NOT NULL,
      created_date DATE,
      last_modified_by VARCHAR(70),
      last_modified_date DATE,
      status VARCHAR(20),
      quantidadeDeRenovacao INT NOT NULL,
      horaLocacao TIME NOT NULL,
      dataLocacao DATE NOT NULL,
      dataPrevisaoTermino DATE NOT NULL,
      horaEncerramento TIME,
      dataEncerramento DATE,
      horaCancelamento TIME,
      dataCancelamento DATE,
      idUsuario BIGINT NOT NULL,
      observacoesEntrega VARCHAR(100),
      observacoesDevolucao VARCHAR(100),

      FOREIGN KEY (idUsuario) REFERENCES users(id)
)ENGINE=InnoDB DEFAULT CHARSET=utf8 auto_increment=1000;



CREATE TABLE IF NOT EXISTS exemplares_livro (
      id BIGINT primary key AUTO_INCREMENT,
      created_by VARCHAR(70) NOT NULL,
      created_date DATE,
      last_modified_by VARCHAR(70),
      last_modified_date DATE,
      codigo_tombamento VARCHAR(50) NOT NULL UNIQUE,
      status_exemplar VARCHAR(20) NOT NULL,
      data_aquisicao DATE,
      condicao VARCHAR(30),
      observacoes VARCHAR(255),
      id_livro BIGINT NOT NULL,

      FOREIGN KEY (id_livro) REFERENCES livros(id)
)ENGINE=InnoDB DEFAULT CHARSET=utf8 auto_increment=1000;



CREATE TABLE IF NOT EXISTS itens_pedido (
      id BIGINT primary key AUTO_INCREMENT,
      created_by VARCHAR(70) NOT NULL,
      created_date DATE,
      last_modified_by VARCHAR(70),
      last_modified_date DATE,
      id_exemplar BIGINT NOT NULL,
      tipo_operacao VARCHAR(20) NOT NULL,
      livro_snapshot_nome VARCHAR(200) NOT NULL,
      livro_snapshot_isbn VARCHAR(30),
      valor_unitario_cobrado DECIMAL(10,2) NOT NULL,
      id_locacao BIGINT,
      id_reserva BIGINT,

      FOREIGN KEY (id_exemplar) REFERENCES exemplares_livro(id),
      FOREIGN KEY (id_locacao) REFERENCES locacoes(id),
      FOREIGN KEY (id_reserva) REFERENCES reservas(id),

      CONSTRAINT chk_item_pedido_operacao
        CHECK ((id_locacao IS NOT NULL AND id_reserva IS NULL)
            OR (id_locacao IS NULL AND id_reserva IS NOT NULL))
)ENGINE=InnoDB DEFAULT CHARSET=utf8 auto_increment=1000;



CREATE TABLE IF NOT EXISTS solicitacoes (
	id BIGINT  primary key AUTO_INCREMENT,
    created_by VARCHAR(70) NOT NULL,
    created_date DATE,
    last_modified_by VARCHAR(70),
    last_modified_date DATE,
    tipo VARCHAR(10) NOT NULL,
    horaSolicitacao TIME NOT NULL,
    dataSolicitacao DATE NOT NULL,
    dataRetiradaExemplar DATE NOT NULL,
    horaRetiradaExemplar TIME NOT NULL,
    idExemplar BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    descricao VARCHAR(255),
    rejeitado BOOLEAN,
    idUsuario BIGINT NOT NULL,

    FOREIGN KEY (idUsuario) REFERENCES users(id)

)ENGINE=InnoDB DEFAULT CHARSET=utf8 auto_increment=1000;
