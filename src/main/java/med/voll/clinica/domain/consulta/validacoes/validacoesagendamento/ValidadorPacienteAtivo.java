package med.voll.clinica.domain.consulta.validacoes.validacoesagendamento;

import jakarta.validation.ValidationException;
import med.voll.clinica.domain.consulta.DadosAgendamentoConsulta;
import med.voll.clinica.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorPacienteAtivo implements ValidadorAgendamentoConsulta {
    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var pacienteAtivo = pacienteRepository.findAtivoById(dados.idPaciente());
        if (!pacienteAtivo){
            throw new ValidationException("Consulta não pode ser agendada com paciente excluído");
        }
    }
}
