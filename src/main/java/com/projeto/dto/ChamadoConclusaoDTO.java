package com.projeto.dto;

import jakarta.validation.constraints.NotBlank;

public record ChamadoConclusaoDTO(
    @NotBlank(message = "A descrição da solução é obrigatória para concluir o chamado") String solucao
) {}
