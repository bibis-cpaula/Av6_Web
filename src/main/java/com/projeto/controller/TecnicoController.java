package com.projeto.controller;

import com.projeto.dto.TecnicoRequestDTO;
import com.projeto.dto.TecnicoResponseDTO;
import com.projeto.service.TecnicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tecnicos")
public class TecnicoController {

    private final TecnicoService service;

    public TecnicoController(TecnicoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TecnicoResponseDTO> cadastrar(@RequestBody @Valid TecnicoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<TecnicoResponseDTO>> listarAtivos() {
        return ResponseEntity.ok(service.listarAtivos());
    }

    @PutMapping("/{id}/disponibilidade")
    public ResponseEntity<TecnicoResponseDTO> alterarDisponibilidade(@PathVariable Long id, @RequestParam Boolean ativo) {
        return ResponseEntity.ok(service.alterarDisponibilidade(id, ativo));
    }
}
