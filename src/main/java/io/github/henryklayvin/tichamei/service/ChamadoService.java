package io.github.henryklayvin.tichamei.service;

import io.github.henryklayvin.tichamei.model.ChamadoEntity;
import io.github.henryklayvin.tichamei.model.StatusChamado;
import io.github.henryklayvin.tichamei.repository.ChamadoRepository;
import io.github.henryklayvin.tichamei.service.notification.NotificadorChamado;
import io.github.henryklayvin.tichamei.service.validator.ValidadorChamado;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChamadoService {
    private final ChamadoRepository repository;
    private final ValidadorChamado validadorChamado;
    private final NotificadorChamado notificadorChamado;

    public ChamadoService(ChamadoRepository repository, ValidadorChamado validadorChamado, NotificadorChamado notificadorChamado) {
        this.repository = repository;
        this.validadorChamado = validadorChamado;
        this.notificadorChamado = notificadorChamado;
    }

    public ChamadoEntity cadastrarChamado(ChamadoEntity chamado) {
        this.validadorChamado.validarChamadoDuplicadoAberto(chamado);
        return this.repository.save(chamado);
    }

    public ChamadoEntity consultarChamadoPorId(UUID id) {
        return this.repository.findById(id).orElse(null);
    }

    public List<ChamadoEntity> listarChamados() {
        return this.repository.findAll();
    }

    public List<ChamadoEntity> filtrarPorStatus(StatusChamado status) {
        return this.repository.findAllByStatus(status);
    }

    public List<ChamadoEntity> filtrarPorSolicitante(String solicitante) {
        return this.repository.findAllBySolicitante(solicitante);
    }

    public String atualizarStatus(UUID id, ChamadoEntity chamado) {

        chamado.setId(id);

        if (this.isStatusConcluido(id)) {
            return "Este chamado já foi concluido!";
        }

        this.repository.save(chamado);

        return this.notificadorChamado.notificar(chamado);
    }

    public Boolean isStatusConcluido(UUID id) {
        return this.consultarChamadoPorId(id).getStatus().equals(StatusChamado.CONCLUIDO);
    }

    public void excluirChamado(UUID id) {
        this.repository.deleteById(id);
    }
}
