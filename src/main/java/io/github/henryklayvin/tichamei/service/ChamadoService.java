package io.github.henryklayvin.tichamei.service;

import io.github.henryklayvin.tichamei.entity.ChamadoEntity;
import io.github.henryklayvin.tichamei.entity.StatusChamado;
import io.github.henryklayvin.tichamei.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChamadoService {
    private ChamadoRepository repository;

    public ChamadoService(ChamadoRepository repository) {
        this.repository = repository;
    }

    public ChamadoEntity cadastrarChamado(ChamadoEntity chamado) {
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

    public void atualizarStatus(ChamadoEntity entity) {
        this.repository.save(entity);
    }

    public void excluirChamado(UUID id) {
        this.repository.deleteById(id);
    }
}
