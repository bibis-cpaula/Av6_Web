package com.projeto.dto;

import com.projeto.entity.PrioridadeChamado;
import com.projeto.entity.StatusChamado;
import java.time.LocalDateTime;

public record ChamadoResponseDTO(
    Long id,
    String titulo,
    String descricao,
    StatusChamado status,
    PrioridadeChamado prioridade,
    String solucao,
    LocalDateTime dataAbertura,
    LocalDateTime dataAtendimento,
    LocalDateTime dataConclusao,
    String nomeUsuario,
    String setorUsuario,
    String nomeTecnico
) {

}
