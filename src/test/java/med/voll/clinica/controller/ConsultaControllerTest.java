package med.voll.clinica.controller;

import med.voll.clinica.domain.consulta.DadosAgendamentoConsulta;
import med.voll.clinica.domain.consulta.DadosDetalhamentoConsulta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;


@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)

class ConsultaControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @WithMockUser
    @DisplayName("Deveria devolver codigo http 400 quando informacoes estao invalidas")
    void agendar_cenario1() throws Exception {

        var response = mvc.perform(
                post("/consultas")
                        .with(csrf())
        ).andReturn().getResponse();

        assertThat(response.getStatus())
                .isEqualTo(HttpStatus.BAD_REQUEST.value());
    }
}