package med.voll.clinica.domain.consulta;

import jakarta.validation.constraints.NotNull;

public record DadosCancelamentosConsulta(
        @NotNull
        Long id,
        @NotNull
        MotivoCancelamento motivo) {
}
