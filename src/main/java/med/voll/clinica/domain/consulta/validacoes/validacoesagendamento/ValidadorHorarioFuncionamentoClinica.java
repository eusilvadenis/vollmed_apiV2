package med.voll.clinica.domain.consulta.validacoes.validacoesagendamento;

import jakarta.validation.ValidationException;
import med.voll.clinica.domain.consulta.DadosAgendamentoConsulta;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
@Component
public class ValidadorHorarioFuncionamentoClinica implements ValidadorAgendamentoConsulta {

    public void validar(DadosAgendamentoConsulta dados) {
        var dataConsulta = dados.data();
        var domingo = dataConsulta.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        var antesDaAbertura = dados.data().getHour() < 7;
        var depoisDoFechamento = dados.data().getHour() > 18;
        if (domingo || antesDaAbertura || depoisDoFechamento) {
            throw new ValidationException("Consulta fora do horário permitido");
        }
    }
}
