package io.github.henryklayvin.tichamei.repository;

import io.github.henryklayvin.tichamei.entity.ChamadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<ChamadoEntity, UUID> {

    List<ChamadoEntity> findAllByStatus(String status);

    List<ChamadoEntity> findAllBySolicitante(String solicitante);
}
