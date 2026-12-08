package com.projeto.service;

import com.projeto.dto.TecnicoRequestDTO;
import com.projeto.dto.TecnicoResponseDTO;
import com.projeto.entity.Tecnico;
import com.projeto.repository.TecnicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TecnicoService {

    private final TecnicoRepository repository;

    public TecnicoService(TecnicoRepository repository) {
        this.repository = repository;
    }

    public TecnicoResponseDTO cadastrar(TecnicoRequestDTO dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Já existe um técnico cadastrado com este e-mail.");
        }
        boolean ativo = dto.ativo() != null ? dto.ativo() : true;
        Tecnico salvo = repository.save(new Tecnico(dto.nome(), dto.email(), dto.especialidade(), ativo));
        return toDTO(salvo);
    }

    public List<TecnicoResponseDTO> listarAtivos() {
        return repository.findByAtivoTrue().stream().map(this::toDTO).toList();
    }

    public TecnicoResponseDTO alterarDisponibilidade(Long id, Boolean ativo) {
        Tecnico tecnico = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Técnico não encontrado."));
        tecnico.setAtivo(ativo);
        return toDTO(repository.save(tecnico));
    }

    private TecnicoResponseDTO toDTO(Tecnico t) {
        return new TecnicoResponseDTO(t.getId(), t.getNome(), t.getEmail(), t.getEspecialidade(), t.getAtivo());
    }
}
