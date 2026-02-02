package med.voll.clinica.domain.consulta.validacoes.validacoesagendamento;

import jakarta.validation.ValidationException;
import med.voll.clinica.domain.consulta.ConsultaRepository;
import med.voll.clinica.domain.consulta.DadosAgendamentoConsulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorMedicoComOutraConsultaNoMesmoHorario implements ValidadorAgendamentoConsulta{
    @Autowired
    private ConsultaRepository repository;

    public void validar(DadosAgendamentoConsulta dados){
        var medicoPossuiOutraConsultaNaData = repository.existsByMedicoIdAndData(dados.idMedico(), dados.data());
        if (medicoPossuiOutraConsultaNaData){
            throw new ValidationException("Médico já possui outra consulta agendada nesse mesmo horário");
        }
    }
}
