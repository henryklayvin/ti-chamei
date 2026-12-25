package io.github.henryklayvin.tichamei.service.notification;

import io.github.henryklayvin.tichamei.model.ChamadoEntity;
import org.springframework.stereotype.Component;

@Component
public class NotificadorChamado {

    public String notificar(ChamadoEntity chamado) {

        return "O STATUS DO SEU CHAMADO FOI ATUALIZADO!\n" +
                "TITÚLO: " + chamado.getTitulo() +
                "\nNOVO STATUS: " + chamado.getStatus();
    }
}
