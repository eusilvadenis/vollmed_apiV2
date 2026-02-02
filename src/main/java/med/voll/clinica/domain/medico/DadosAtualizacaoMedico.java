package med.voll.clinica.domain.medico;

import med.voll.clinica.domain.endereco.DadosEndereco;

public record DadosAtualizacaoMedico(Long id, String nome, String telefone, DadosEndereco endereco) {
}
