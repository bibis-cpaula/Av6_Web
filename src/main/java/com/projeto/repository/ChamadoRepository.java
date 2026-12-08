package com.projeto.repository;

import com.projeto.entity.Chamado;
import com.projeto.entity.PrioridadeChamado;
import com.projeto.entity.StatusChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findByStatus(StatusChamado status);
    List<Chamado> findByPrioridade(PrioridadeChamado prioridade);
    List<Chamado> findByUsuarioId(Long usuarioId);
    List<Chamado> findByTecnicoId(Long tecnicoId);
    List<Chamado> findByStatusAndPrioridade(StatusChamado status, PrioridadeChamado prioridade);
}
