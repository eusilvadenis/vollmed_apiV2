package med.voll.clinica.domain.consulta.validacoes.validacoesagendamento;

import jakarta.validation.ValidationException;
import med.voll.clinica.domain.consulta.DadosAgendamentoConsulta;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidadorHorarioAntecedencia implements ValidadorAgendamentoConsulta {

    public void validar(DadosAgendamentoConsulta dados) {
        var agora = LocalDateTime.now();
        var consulta = dados.data();
        var diferencaEmMinutos = Duration.between(agora, consulta).toMinutes();
        if (diferencaEmMinutos < 30){
            throw new ValidationException("Consulta deve ser marcada com no minimo 30 minutos de antecedencia");
        }
    }
}
