package com.system.bibliotec.repository;

import com.system.bibliotec.model.ExemplarLivro;
import com.system.bibliotec.model.enums.StatusExemplar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExemplarLivroRepository extends JpaRepository<ExemplarLivro, Long> {

    Optional<ExemplarLivro> findByCodigoTombamento(String codigoTombamento);

    List<ExemplarLivro> findAllByLivroId(Long idLivro);

    List<ExemplarLivro> findAllByLivroIdAndStatusExemplar(Long idLivro, StatusExemplar status);

    Optional<ExemplarLivro> findFirstByLivroIdAndStatusExemplar(Long idLivro, StatusExemplar status);

    @Query("select count(e) from ExemplarLivro e where e.livro.id = :idLivro and e.statusExemplar = :status")
    long countByLivroAndStatus(@Param("idLivro") Long idLivro, @Param("status") StatusExemplar status);

    @Query("select count(e) from ExemplarLivro e where e.livro.id = :idLivro")
    long countByLivro(@Param("idLivro") Long idLivro);

}
