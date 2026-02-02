package med.voll.clinica.domain.paciente;

import med.voll.clinica.domain.endereco.DadosEndereco;

public record DadosAtualizacaoPaciente(Long id, String nome, String email, String cpf, DadosEndereco endereco) {
}
