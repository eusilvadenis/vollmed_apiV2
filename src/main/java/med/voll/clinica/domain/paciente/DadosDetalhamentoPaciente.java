package med.voll.clinica.domain.paciente;

import med.voll.clinica.domain.endereco.Endereco;

public record DadosDetalhamentoPaciente(String nome, String cpf, String telefone, Endereco endereco) {

    public DadosDetalhamentoPaciente(Paciente paciente){
        this(paciente.getNome(), paciente.getCpf(), paciente.getTelefone(), paciente.getEndereco());
    }
}
