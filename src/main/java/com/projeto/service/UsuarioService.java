package com.projeto.service;

import com.projeto.dto.UsuarioRequestDTO;
import com.projeto.dto.UsuarioResponseDTO;
import com.projeto.entity.Usuario;
import com.projeto.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Já existe um usuário cadastrado com este e-mail.");
        }
        Usuario salvo = repository.save(new Usuario(dto.nome(), dto.email(), dto.setor()));
        return toDTO(salvo);
    }

    public List<UsuarioResponseDTO> listarTodos() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));
        return toDTO(usuario);
    }

    private UsuarioResponseDTO toDTO(Usuario u) {
        return new UsuarioResponseDTO(u.getId(), u.getNome(), u.getEmail(), u.getSetor());
    }
}
