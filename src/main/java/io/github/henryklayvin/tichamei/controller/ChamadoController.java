package io.github.henryklayvin.tichamei.controller;

import io.github.henryklayvin.tichamei.entity.ChamadoEntity;
import io.github.henryklayvin.tichamei.entity.StatusChamado;
import io.github.henryklayvin.tichamei.service.ChamadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("chamados")
public class ChamadoController {
    private ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @PostMapping
    public ChamadoEntity cadastrarChamado(@RequestBody ChamadoEntity chamado){
        return this.service.cadastrarChamado(chamado);
    }

    @GetMapping("{id}")
    public ChamadoEntity consultarChamadoPorId(@PathVariable("id") UUID id) {
        return this.service.consultarChamadoPorId(id);
    }

    @GetMapping
    public List<ChamadoEntity> listarChamados() {
        return this.service.listarChamados();
    }

    @GetMapping(params = "status")
    public List<ChamadoEntity> filtrarPorStatus(@RequestParam("status") StatusChamado status) {
        return this.service.filtrarPorStatus(status);
    }

    @GetMapping(params = "solicitante")
    public List<ChamadoEntity> filtrarPorSolicitante(@RequestParam("solicitante") String solicitante) {
        return this.service.filtrarPorSolicitante(solicitante);
    }

    @PutMapping("{id}/status")
    public void atualizarStatus(@PathVariable("id") UUID id, @RequestBody ChamadoEntity chamado) {
        chamado.setId(id);
        this.service.atualizarStatus(chamado);
    }

    @DeleteMapping("{id}")
    public void excluirChamado(@PathVariable("id") UUID id) {
        this.service.excluirChamado(id);
    }
}
