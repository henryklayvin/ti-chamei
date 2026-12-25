package io.github.henryklayvin.tichamei.repository;

import io.github.henryklayvin.tichamei.model.ChamadoEntity;
import io.github.henryklayvin.tichamei.model.StatusChamado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<ChamadoEntity, UUID> {

    List<ChamadoEntity> findAllByStatus(StatusChamado status);

    List<ChamadoEntity> findAllBySolicitante(String solicitante);

    boolean existsByEmailSolicitanteAndTituloAndStatus(String emailSolicitante, String titulo, StatusChamado status);
}
