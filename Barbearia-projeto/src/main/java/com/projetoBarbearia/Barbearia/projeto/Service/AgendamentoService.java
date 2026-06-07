package com.projetoBarbearia.Barbearia.projeto.Service;

import com.projetoBarbearia.Barbearia.projeto.DTO.AgendamentoRequestDTO;
import com.projetoBarbearia.Barbearia.projeto.DTO.AgendamentoResponseDTO;
import com.projetoBarbearia.Barbearia.projeto.Entity.Agendamento;
import com.projetoBarbearia.Barbearia.projeto.Entity.Usuario;
import com.projetoBarbearia.Barbearia.projeto.Entity.Servico;
import com.projetoBarbearia.Barbearia.projeto.Entity.StatusAgendamento;
import com.projetoBarbearia.Barbearia.projeto.Repository.AgendamentoRepository;
import com.projetoBarbearia.Barbearia.projeto.Repository.UsuarioRepository; // Supondo que já existam
import com.projetoBarbearia.Barbearia.projeto.Repository.ServicoRepository; // Supondo que já existam
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ServicoRepository servicoRepository;

    // Injeção de dependências por construtor
    public AgendamentoService(AgendamentoRepository agendamentoRepository,
                              UsuarioRepository usuarioRepository,
                              ServicoRepository servicoRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.usuarioRepository = usuarioRepository;
        this.servicoRepository = servicoRepository;
    }

    @Transactional
    public AgendamentoResponseDTO agendar(AgendamentoRequestDTO dto) {
        // 1. Busca as entidades no banco e lança erro se não existirem
        Usuario cliente = usuarioRepository.findById(dto.clienteID())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        Usuario barbeiro = usuarioRepository.findById(dto.barbeiroID())
                .orElseThrow(() -> new RuntimeException("Barbeiro não encontrado"));
        Servico servico = servicoRepository.findById(dto.servicoID())
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));

        // 2. Calcula a data/hora de fim baseada na duração do serviço (Ex: 30 min, 60 min)
        LocalDateTime dataHoraFim = dto.dataHoraInicio().plusMinutes(servico.getDuracaoMinutos());

        // 3. Validação Crucial: Evitar choque de horários na agenda do barbeiro
        boolean conflito = agendamentoRepository.existeConflitoHorario(barbeiro.getId(), dto.dataHoraInicio(), dataHoraFim);
        if (conflito) {
            throw new RuntimeException("O barbeiro já possui um agendamento nesse horário!");
        }

        // 4. Instancia e popula a Entidade do Hibernate
        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setBarbeiro(barbeiro);
        agendamento.setServico(servico);
        agendamento.setDataHoraInicio(dto.dataHoraInicio());
        agendamento.setDataHoraFim(dataHoraFim);
        agendamento.setStatus(StatusAgendamento.AGENDADO);

        // 5. Salva no banco de dados
        agendamento = agendamentoRepository.save(agendamento);

        // 6. Transforma a Entidade salva em DTO de resposta para enviar ao React
        return converterParaDTO(agendamento);
    }

    @Transactional(readOnly = true)
    public List<AgendamentoResponseDTO> listarPorBarbeiro(Long barbeiroId) {
        return agendamentoRepository.findByBarbeiroId(barbeiroId).stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void cancelar(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
        agendamento.setStatus(StatusAgendamento.CANCELADO);
        agendamentoRepository.save(agendamento);
    }

    // Método auxiliar de conversão Entity -> DTO
    private AgendamentoResponseDTO converterParaDTO(Agendamento agendamento) {
        return new AgendamentoResponseDTO(
                agendamento.getAgendamentoID(),
                agendamento.getCliente().getNome(),
                agendamento.getBarbeiro().getNome(),
                agendamento.getServico().getNome(),
                agendamento.getDataHoraInicio(),
                agendamento.getDataHoraFim(),
                agendamento.getStatus()
        );
    }
}