package com.projeto.service;

import com.projeto.dto.ChamadoConclusaoDTO;
import com.projeto.dto.ChamadoRequestDTO;
import com.projeto.dto.ChamadoResponseDTO;
import com.projeto.entity.*;
import com.projeto.repository.ChamadoRepository;
import com.projeto.repository.TecnicoRepository;
import com.projeto.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TecnicoRepository tecnicoRepository;

    public ChamadoService(ChamadoRepository chamadoRepository,
                          UsuarioRepository usuarioRepository,
                          TecnicoRepository tecnicoRepository) {
        this.chamadoRepository = chamadoRepository;
        this.usuarioRepository = usuarioRepository;
        this.tecnicoRepository = tecnicoRepository;
    }

    // ETAPA 1: Abertura de chamado
    @Transactional
    public ChamadoResponseDTO abrirChamado(ChamadoRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuário solicitante não encontrado."));

        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setPrioridade(dto.prioridade() != null ? dto.prioridade() : PrioridadeChamado.MEDIA);
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());
        chamado.setUsuario(usuario);

        return toDTO(chamadoRepository.save(chamado));
    }

    // Consultas com filtros
    public List<ChamadoResponseDTO> listarComFiltros(StatusChamado status, PrioridadeChamado prioridade, Long tecnicoId, Long usuarioId) {
        List<Chamado> chamados;

        if (status != null && prioridade != null) {
            chamados = chamadoRepository.findByStatusAndPrioridade(status, prioridade);
        } else if (status != null) {
            chamados = chamadoRepository.findByStatus(status);
        } else if (prioridade != null) {
            chamados = chamadoRepository.findByPrioridade(prioridade);
        } else if (tecnicoId != null) {
            chamados = chamadoRepository.findByTecnicoId(tecnicoId);
        } else if (usuarioId != null) {
            chamados = chamadoRepository.findByUsuarioId(usuarioId);
        } else {
            chamados = chamadoRepository.findAll();
        }

        return chamados.stream().map(this::toDTO).toList();
    }

    public ChamadoResponseDTO buscarPorId(Long id) {
        Chamado chamado = chamadoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));
        return toDTO(chamado);
    }

    // ETAPA 2: Atribuição de técnico e início de atendimento
    @Transactional
    public ChamadoResponseDTO atribuirTecnico(Long chamadoId, Long tecnicoId) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));

        if (chamado.getStatus() == StatusChamado.CONCLUIDO || chamado.getStatus() == StatusChamado.CANCELADO) {
            throw new IllegalArgumentException("Não é possível atribuir técnico a um chamado já finalizado.");
        }

        Tecnico tecnico = tecnicoRepository.findById(tecnicoId)
                .orElseThrow(() -> new IllegalArgumentException("Técnico não encontrado."));

        if (!tecnico.getAtivo()) {
            throw new IllegalArgumentException("Este técnico está inativo e não pode receber novos chamados.");
        }

        chamado.setTecnico(tecnico);
        chamado.setStatus(StatusChamado.EM_ATENDIMENTO);
        if (chamado.getDataAtendimento() == null) {
            chamado.setDataAtendimento(LocalDateTime.now());
        }

        return toDTO(chamadoRepository.save(chamado));
    }

    // ETAPA 3: Conclusão do chamado
    @Transactional
    public ChamadoResponseDTO concluirChamado(Long chamadoId, ChamadoConclusaoDTO dto) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));

        if (chamado.getStatus() == StatusChamado.CONCLUIDO) {
            throw new IllegalArgumentException("Este chamado já foi concluído anteriormente.");
        }
        if (chamado.getStatus() == StatusChamado.CANCELADO) {
            throw new IllegalArgumentException("Não é possível concluir um chamado cancelado.");
        }
        if (chamado.getTecnico() == null || chamado.getStatus() != StatusChamado.EM_ATENDIMENTO) {
            throw new IllegalArgumentException("O chamado precisa ter um técnico atribuído e estar EM_ATENDIMENTO antes de ser concluído.");
        }

        chamado.setSolucao(dto.solucao());
        chamado.setStatus(StatusChamado.CONCLUIDO);
        chamado.setDataConclusao(LocalDateTime.now());

        return toDTO(chamadoRepository.save(chamado));
    }

    @Transactional
    public ChamadoResponseDTO cancelarChamado(Long chamadoId) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado."));

        if (chamado.getStatus() == StatusChamado.CONCLUIDO) {
            throw new IllegalArgumentException("Não é possível cancelar um chamado que já foi concluído.");
        }

        chamado.setStatus(StatusChamado.CANCELADO);
        return toDTO(chamadoRepository.save(chamado));
    }

    private ChamadoResponseDTO toDTO(Chamado c) {
        return new ChamadoResponseDTO(
                c.getId(),
                c.getTitulo(),
                c.getDescricao(),
                c.getStatus(),
                c.getPrioridade(),
                c.getSolucao(),
                c.getDataAbertura(),
                c.getDataAtendimento(),
                c.getDataConclusao(),
                c.getUsuario().getNome(),
                c.getUsuario().getSetor(),
                c.getTecnico() != null ? c.getTecnico().getNome() : "Aguardando técnico"
        );
    }
}
