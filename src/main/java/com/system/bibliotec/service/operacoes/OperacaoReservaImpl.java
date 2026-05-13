package com.system.bibliotec.service.operacoes;

import java.util.List;

import com.system.bibliotec.service.mapper.MapeadorReserva;

import com.system.bibliotec.service.validation.ITriagemReservaELocacao;
import com.system.bibliotec.service.vm.ReservaCanceladaVM;
import com.system.bibliotec.service.vm.ReservaVM;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.system.bibliotec.config.ConstantsUtils;
import com.system.bibliotec.exception.OperacaoCanceladaException;
import com.system.bibliotec.exception.ReservaInexistenteException;
import com.system.bibliotec.model.ExemplarLivro;
import com.system.bibliotec.model.ItemPedido;
import com.system.bibliotec.model.Livro;
import com.system.bibliotec.model.Reservas;
import com.system.bibliotec.model.Solicitacoes;
import com.system.bibliotec.model.Usuario;
import com.system.bibliotec.model.enums.Status;
import com.system.bibliotec.model.enums.TipoSolicitacao;
import com.system.bibliotec.repository.ReservaRepository;

import com.system.bibliotec.repository.TipoUsuarioVORepository;
import com.system.bibliotec.security.AuthoritiesConstantsUltis;
import com.system.bibliotec.security.SecurityUtils;
import com.system.bibliotec.service.ExemplarLivroService;
import com.system.bibliotec.service.LivroService;
import com.system.bibliotec.service.SolicitacaoService;
import com.system.bibliotec.service.UserService;

import com.system.bibliotec.service.dto.SolicitacaoReservaDTO;
import com.system.bibliotec.service.ultis.HoraDiasDataLocalService;

import com.system.bibliotec.service.validation.IValidaLivro;
import com.system.bibliotec.service.validation.IValidaPessoa;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class OperacaoReservaImpl implements IOperacaoReserva {

    private static final String USUARIO_NAO_LOCALIZADO = "Usuario Não Localizado. Error Interno do servidor";

    private final ReservaRepository repository;

    private final LivroService livroService;

    private final IValidaLivro validadorLivro;

    private final IValidaPessoa validadorCliente;

    private final UserService userService;

    private final TipoUsuarioVORepository tipoUsuarioVORepository;

    private final MapeadorReserva mapper;

    private final SolicitacaoService solicitacaoService;

    private final ITriagemReservaELocacao<Reservas, Livro, Long, Usuario> triagemInicialReserva;

    private final ExemplarLivroService exemplarLivroService;

    @Autowired
    public OperacaoReservaImpl(ReservaRepository repository, LivroService livroService, IValidaLivro validadorLivro,
                               IValidaPessoa validadorCliente, UserService userService, TipoUsuarioVORepository tipoUsuarioVORepository,
                               MapeadorReserva mapper, ITriagemReservaELocacao<Reservas, Livro, Long, Usuario> triagemInicialReserva,
                               SolicitacaoService solicitacaoService, ExemplarLivroService exemplarLivroService) {

        this.repository = repository;
        this.livroService = livroService;
        this.validadorLivro = validadorLivro;
        this.validadorCliente = validadorCliente;
        this.userService = userService;
        this.tipoUsuarioVORepository = tipoUsuarioVORepository;
        this.mapper = mapper;
        this.triagemInicialReserva = triagemInicialReserva;
        this.solicitacaoService = solicitacaoService;
        this.exemplarLivroService = exemplarLivroService;
    }

    @Transactional
    @Override
    public ReservaVM reservaLivro(SolicitacaoReservaDTO dto) {

        log.info("Iniciando Processo de reserva de livro: Usuario");

        Solicitacoes s = new Solicitacoes();

        s.setTipo(TipoSolicitacao.RESERVA);
        s.setIdExemplar(dto.getIdLivro());
        s.setDataRetiradaExemplar(dto.getDataRetiradaExemplar());
        s.setHoraRetiradaExemplar(dto.getHoraRetiradaExemplar());

        Livro l = livroService.findByIdLivro(dto.getIdLivro());

        Reservas r = new Reservas();

        Usuario cliente;

        if (SecurityUtils.isCurrentUserInRole(AuthoritiesConstantsUltis.ROLE_ADMIN)
                || SecurityUtils.isCurrentUserInRole(AuthoritiesConstantsUltis.ROLE_USER_SYSTEM)) {

            cliente = userService.findByIdCliente(dto.getIdClienteCheckin());
            s.setUsuario(cliente);

        } else {

            cliente = userService.findOneByUsuarioContexto();
            s.setUsuario(cliente);
        }

        try {
            validadorCliente.validacaoFisicaEJuridica(cliente);
        } catch (Exception e) {

            solicitacaoService.updateStatusAndDescricao(s, Status.RECUSADA,
                    "Item não permitido devido " + e.getMessage(), true);

            throw new OperacaoCanceladaException(
                    "Operação não permitida. Foi detectado inconsistência em seus dados. " + e.getMessage());
        }

        try {

            triagemInicialReserva.triagemReservaELocacao(r, l, l.getId(), cliente);

        } catch (Exception e) {

            solicitacaoService.updateStatusAndDescricao(s, Status.RECUSADA,
                    "Item não permitido devido " + e.getMessage(), true);

            throw new OperacaoCanceladaException(
                    "Operação não permitida. Foi detectado inconsistência na Triagem. " + e.getMessage());
        }

        try {
            validadorLivro.validaLivro(l);
        } catch (Exception e) {
            solicitacaoService.updateStatusAndDescricao(s, Status.RECUSADA,
                    "Item não permitido devido " + e.getMessage(), true);

            throw new OperacaoCanceladaException(
                    "Operação não permitida. Foi detectado inconsistência na Triagem do Exemplar. " + e.getMessage());
        }

        r.setUsuario(cliente);
        s.setRejeitado(false);
        s.setStatus(Status.HOMOLOGADA);

        solicitacaoService.gravarHistorico(s);

        r.setHoraReserva(HoraDiasDataLocalService.horaLocal());
        r.setDataReserva(HoraDiasDataLocalService.dataLocal());
        r.setDataPrevisaoTermino(HoraDiasDataLocalService.dataReservaLimite());
        r.setStatus(ConstantsUtils.DEFAULT_VALUE_STATUSRESERVA_ATIVA);
        r.setDataRetiradaLivro(dto.getDataRetiradaExemplar());
        r.setHoraRetiradaLivro(dto.getHoraRetiradaExemplar());

        ExemplarLivro exemplar = exemplarLivroService.reservarPrimeiroDisponivel(dto.getIdLivro());
        r.adicionarItem(ItemPedido.snapshotDeReserva(exemplar, r));

        log.info("Livro Reservado:" + dto.getIdLivro());

        return mapper.reservaParaReservaVM(repository.saveAndFlush(r));
    }

    @Override
    @Transactional
    public ReservaCanceladaVM cancelarReserva(Long idReserva) {

        Reservas r = findByIdReservaAtivaParaUsuario(idReserva);

        r.setStatus(ConstantsUtils.DEFAULT_VALUE_STATUSRESERVA_CANCELADA);

        liberarExemplaresDaReserva(r);

        repository.save(r);
        repository.flush();

        return mapper.reservaParaReservaCanceladaVM(r);

    }

    private void liberarExemplaresDaReserva(Reservas reserva) {
        if (reserva.getItens() == null) {
            return;
        }
        for (ItemPedido item : reserva.getItens()) {
            exemplarLivroService.marcarComoDisponivel(item.getExemplar());
        }
    }

    @Override
    public List<ReservaVM> findAllByReservaDoUsuario(Pageable pageable) {

        return mapper.reservaParaReservaVM(repository.findAllGenericObjectToUser(pageable).orElseThrow(
                () -> new ReservaInexistenteException("Não foi localizada nenhum registro em nossa Base de dados")));

    }

    @Override
    public ReservaVM findByIdReserva(Long id) {

        return repository.findOneGenericObjectToUser(id).map(mapper::reservaParaReservaVM)
                .orElseThrow(() -> new ReservaInexistenteException("Reserva não localizada em nossos registros"));

    }

    public Reservas findByIdReservaAtivaParaUsuario(Long id) {

        return repository.findOneGenericObjectAtivoToUser(id).orElseThrow(
                () -> new ReservaInexistenteException("Reserva não localizada ou Já Cancelada em sua Base de dados"));

    }

    public boolean existsByIdReserva(Long idReserva) {
        return repository.existsById(idReserva);
    }

}
