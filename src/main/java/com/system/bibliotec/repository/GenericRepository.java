package com.system.bibliotec.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.system.bibliotec.model.AbstractAuditingEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@NoRepositoryBean
public interface GenericRepository<T extends AbstractAuditingEntity, ID extends Long>
        extends PagingAndSortingRepository<T, ID> {


    @Query("select count(e) from #{#entityName} e join e.itens i where e.status = 'ATIVA' and i.exemplar.livro.id =?1 and e.createdBy =?#{principal}")
    int isAtivaToUserContextAndlivro(Long idLivro);

    @Query("select count(e) from #{#entityName} e join e.itens i where e.status = 'ATIVA' and i.exemplar.livro.id =?1 and e.usuario.id =?2")
    int isAtivaToUserContextAndlivro(Long idLivro, Long idUsuario);

    @Query("select count(e) from #{#entityName} e where e.status =?1 and e.createdBy =?#{principal}")
    int quantidadeStatusDoUsuario(String status);

    @Query("select count(e) from #{#entityName} e where e.status =?1 and e.usuario.id =?2")
    int quantidadeStatusDoUsuario(String status, long idUsuario);

    @Query("select e from #{#entityName} e where e.id =?1 and e.status = 'ATIVA' and e.usuario.email=?#{principal}")
    Optional<T> findOneGenericObjectAtivoToUser(Long id);

    @Query("select e from #{#entityName} e where e.id =?1 and e.status = 'ATIVA' and e.usuario.id=?2")
    Optional<T> findOneGenericObjectAtivoToUser(Long id, long idUsuario);

    @Query("select distinct e from #{#entityName} e join e.itens i where i.exemplar.livro.id =?1 and e.status = 'ATIVA' and e.usuario.email=?#{principal}")
    Optional<T> findOneGenericObjectAtivoToUserAndLivro(Long idLivro);

    @Query("select distinct e from #{#entityName} e join e.itens i where i.exemplar.livro.id =?1 and e.status = 'ATIVA' and e.usuario.id=?2")
    Optional<T> findOneGenericObjectAtivoToUserAndLivro(Long idLivro, long idUsuario);

    @Query("select e from #{#entityName} e where e.id =?1 and e.status = 'ATIVA' and e.usuario.email=?#{principal}")
    Optional<T> findOneGenericObjectToUser(Long id);

    @Query("select e from #{#entityName} e where e.id =?1 and e.status = 'ATIVA' and e.usuario.id=?2")
    Optional<T> findOneGenericObjectToUser(Long id, long idUsuario);

    @Query("select e from #{#entityName} e where e.status = 'ATIVA' and e.usuario.email=?#{principal}")
    Optional<List<T>> findAllGenericObjectAtivoToUser(Pageable pageable);

    @Query("select e from #{#entityName} e where e.status = 'ATIVA' and e.usuario.id=?1")
    Optional<List<T>> findAllGenericObjectAtivoToUser(long idUsuario, Pageable pageable);

    @Query("select e from #{#entityName} e where e.status = 'ATIVA'")
    Optional<List<T>> findAllGenericObjectAtivo();

    @Query("select e from #{#entityName} e where e.status = 'ATIVA'")
    Optional<List<T>> findAllGenericObjectAtivo(Pageable pageable);

    @Query("select e from #{#entityName} e where e.usuario.email=?#{principal}")
    Optional<List<T>> findAllGenericObjectToUser(Pageable pageable);

    @Query("select e from #{#entityName} e where e.usuario.id=?1")
    Optional<List<T>> findAllGenericObjectToUser(long idUsuario, Pageable pageable);

    @Query("select e from #{#entityName} e where e.id =?1")
    Optional<T> findById(Long id);

    @Transactional
    @Modifying
    @Query("update #{#entityName} e set e.status='CANCELADA' where e.id=?1 and e.usuario.email = ?#{principal}")
    void delete(Long id);

    @Transactional
    @Modifying
    @Query("update #{#entityName} e set e.status='CANCELADA' where e.id=?1 and e.usuario.id = ?2")
    void delete(Long id, long idUsuario);

    @Override
    @Transactional
    @Modifying
    default void delete(T t) {
        delete(t.getId());
    }

    @Transactional
    @Modifying
    default void delete(T t, long idUsuario) {
        delete(t.getId(), idUsuario);
    }
}
