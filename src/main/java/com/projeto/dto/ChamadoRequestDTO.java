package com.projeto.dto;

import com.projeto.entity.PrioridadeChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChamadoRequestDTO(
    @NotBlank(message = "Título é obrigatório") @Size(max = 150, message = "Título deve ter no máximo 150 caracteres") String titulo,
    @NotBlank(message = "Descrição é obrigatória") String descricao,
    PrioridadeChamado prioridade,
    @NotNull(message = "ID do usuário é obrigatório") Long usuarioId
) {}
