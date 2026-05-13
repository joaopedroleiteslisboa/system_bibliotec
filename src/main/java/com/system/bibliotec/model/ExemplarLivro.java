package com.system.bibliotec.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.system.bibliotec.model.enums.StatusExemplar;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@Getter
@Setter
@ToString(exclude = "livro")
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "exemplares_livro")
public class ExemplarLivro extends AbstractAuditingEntity {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Informe o código de tombamento")
    @Size(max = 50)
    @Column(name = "codigo_tombamento", length = 50, nullable = false, unique = true)
    private String codigoTombamento;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status_exemplar", length = 20, nullable = false)
    private StatusExemplar statusExemplar;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    @Column(name = "data_aquisicao")
    private LocalDate dataAquisicao;

    @Size(max = 30)
    @Column(name = "condicao", length = 30)
    private String condicao;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Size(max = 255)
    @Column(name = "observacoes", length = 255)
    private String observacoes;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_livro", nullable = false)
    private Livro livro;

}
