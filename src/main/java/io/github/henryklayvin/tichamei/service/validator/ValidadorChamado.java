package io.github.henryklayvin.tichamei.service.validator;

import io.github.henryklayvin.tichamei.model.ChamadoEntity;
import io.github.henryklayvin.tichamei.model.StatusChamado;
import io.github.henryklayvin.tichamei.repository.ChamadoRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidadorChamado {
    private ChamadoRepository repository;

    public ValidadorChamado(ChamadoRepository repository) {
        this.repository = repository;
    }

    public void validarChamadoDuplicadoAberto(ChamadoEntity chamado) {
        if (this.repository.existsByEmailSolicitanteAndTituloAndStatus(
                chamado.getEmailSolicitante(),
                chamado.getTitulo(),
                StatusChamado.ABERTO)) {
            throw new IllegalArgumentException("Este chamado já existe!");
        }
    }
}
