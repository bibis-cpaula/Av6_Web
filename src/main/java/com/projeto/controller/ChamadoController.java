package com.projeto.controller;

import com.projeto.dto.ChamadoConclusaoDTO;
import com.projeto.dto.ChamadoRequestDTO;
import com.projeto.dto.ChamadoResponseDTO;
import com.projeto.entity.PrioridadeChamado;
import com.projeto.entity.StatusChamado;
import com.projeto.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> abrir(@RequestBody @Valid ChamadoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.abrirChamado(dto));
    }

    @GetMapping
    public ResponseEntity<List<ChamadoResponseDTO>> listar(
            @RequestParam(required = false) StatusChamado status,
            @RequestParam(required = false) PrioridadeChamado prioridade,
            @RequestParam(required = false) Long tecnicoId,
            @RequestParam(required = false) Long usuarioId) {
        return ResponseEntity.ok(service.listarComFiltros(status, prioridade, tecnicoId, usuarioId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}/atribuir")
    public ResponseEntity<ChamadoResponseDTO> atribuirTecnico(@PathVariable Long id, @RequestParam Long tecnicoId) {
        return ResponseEntity.ok(service.atribuirTecnico(id, tecnicoId));
    }

    @PutMapping("/{id}/concluir")
    public ResponseEntity<ChamadoResponseDTO> concluir(@PathVariable Long id, @RequestBody @Valid ChamadoConclusaoDTO dto) {
        return ResponseEntity.ok(service.concluirChamado(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelarChamado(id));
    }
}
