package med.voll.clinica.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import med.voll.clinica.domain.consulta.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consultas")
@SecurityRequirement(name = "bearer-key")
public class ConsultaController {

   @Autowired
   AgendaDeConsulta agenda;


    @PostMapping
    @Transactional
    public ResponseEntity agendar(@RequestBody DadosAgendamentoConsulta dados){
        var dto = agenda.agendar(dados);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping
    @Transactional
    public ResponseEntity cancelar(@RequestBody DadosCancelamentosConsulta dados){
        agenda.cancelar(dados);
        return ResponseEntity.noContent().build();
    }

}
