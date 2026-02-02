package med.voll.clinica.domain.consulta;

import jakarta.validation.ValidationException;
import med.voll.clinica.domain.consulta.validacoes.validacoesagendamento.ValidadorAgendamentoConsulta;
import med.voll.clinica.domain.consulta.validacoes.validacoescancelamento.ValidadorCancelamentoConsulta;
import med.voll.clinica.domain.medico.Medico;
import med.voll.clinica.domain.medico.MedicoRepository;
import med.voll.clinica.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaDeConsulta {
    @Autowired
    ConsultaRepository consultaRepository;

    @Autowired
    MedicoRepository medicoRepository;

    @Autowired
    PacienteRepository pacienteRepository;

    @Autowired
    private List<ValidadorAgendamentoConsulta> validador;

    @Autowired
    private List<ValidadorCancelamentoConsulta> validadorCancelamento;

    public void cancelar(DadosCancelamentosConsulta dados) {
        if (!consultaRepository.existsById(dados.id())) {
            throw new ValidationException("Id da consulta informado não existe!");
        }
        validadorCancelamento.forEach(v -> v.validarCancelamento(dados));

        var consulta = consultaRepository.getReferenceById(dados.id());
        consulta.cancelar(dados.motivo());

    }

    public DadosDetalhamentoConsulta agendar(DadosAgendamentoConsulta dados) {
        if (!pacienteRepository.existsById(dados.idPaciente())) {
            throw new ValidationException("Id do Paciente informado não existe!");
        }
        if (dados.idMedico() != null && !medicoRepository.existsById(dados.idMedico())) {
            throw new ValidationException("Id do médico informado não existe!");
        }
        validador.forEach(v -> v.validar(dados));

        var paciente = pacienteRepository.getReferenceById(dados.idPaciente());
        var medico = escolherMedico(dados);
        if (medico == null){
            throw new ValidationException("Não existe médico disponivel nessa data!");
        }
        var consulta = new Consulta(null, medico, paciente, dados.data(), null);
        consultaRepository.save(consulta);
        return new DadosDetalhamentoConsulta(consulta);
    }

    private Medico escolherMedico(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() != null) {
            return medicoRepository.getReferenceById(dados.idMedico());
        }
        if (dados.especialidade() == null) {
            throw new ValidationException("Especialidade é obrigatória quando médico não for escolhido");
        }
        return medicoRepository.escolherMedicoAleatorioLivreNaData(dados.especialidade(), dados.data());
    }
}