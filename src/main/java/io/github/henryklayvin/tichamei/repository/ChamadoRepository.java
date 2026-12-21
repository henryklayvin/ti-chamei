package io.github.henryklayvin.tichamei.repository;

import io.github.henryklayvin.tichamei.entity.ChamadoEntity;
import io.github.henryklayvin.tichamei.entity.StatusChamado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<ChamadoEntity, UUID> {

    List<ChamadoEntity> findAllByStatus(StatusChamado status);

    List<ChamadoEntity> findAllBySolicitante(String solicitante);
}
