package med.voll.clinica.domain.consulta.validacoes.validacoescancelamento;

import jakarta.validation.ValidationException;
import med.voll.clinica.domain.consulta.ConsultaRepository;
import med.voll.clinica.domain.consulta.DadosCancelamentosConsulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidadorUmDiaDeAntecedencia implements ValidadorCancelamentoConsulta {

    @Autowired
    ConsultaRepository consultaRepository;

    public void validarCancelamento(DadosCancelamentosConsulta dados){
        var agora = LocalDateTime.now();
        var consulta = consultaRepository.getReferenceById(dados.id());
        var horaConsulta = consulta.getData();
        var diferenca = Duration.between(agora, horaConsulta).toHours();
        if (diferenca < 24){
            throw new ValidationException("Consulta só pode ser cancelada com no minimo 24 horas de antecedencia");
        }
    }
}
