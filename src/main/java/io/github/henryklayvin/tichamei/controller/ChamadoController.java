package io.github.henryklayvin.tichamei.controller;

import io.github.henryklayvin.tichamei.model.ChamadoEntity;
import io.github.henryklayvin.tichamei.model.StatusChamado;
import io.github.henryklayvin.tichamei.service.ChamadoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
    public ChamadoEntity cadastrarChamado(@RequestBody ChamadoEntity chamado) {
        try {
            return this.service.cadastrarChamado(chamado);
        } catch (IllegalArgumentException e) {
            var mensagemErro = e.getMessage();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagemErro);
        }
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
    public String atualizarStatus(@PathVariable("id") UUID id, @RequestBody ChamadoEntity chamado) {
        chamado.setId(id);
        return this.service.atualizarStatus(chamado);
    }

    @DeleteMapping("{id}")
    public void excluirChamado(@PathVariable("id") UUID id) {
        this.service.excluirChamado(id);
    }
}
