package com.fatec.todo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fatec.todo.model.Tarefa;
import com.fatec.todo.repository.TarefaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class TarefaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        tarefaRepository.deleteAll();
    }

    @Test
    void deveCriarTarefaComSucesso() throws Exception {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Estudar Spring Boot");
        tarefa.setDescricao("Praticar CRUD e Testes");
        tarefa.setStatus("PENDENTE");
        tarefa.setObservacoes("Focar em JUnit 5");

        mockMvc.perform(post("/api/tarefas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tarefa)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Estudar Spring Boot"))
                .andExpect(jsonPath("$.status").value("PENDENTE"));
    }

    @Test
    void deveListarTarefas() throws Exception {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Tarefa Teste");
        tarefa.setStatus("CONCLUIDA");
        tarefaRepository.save(tarefa);

        mockMvc.perform(get("/api/tarefas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Tarefa Teste"));
    }

    @Test
    void deveDeletarTarefa() throws Exception {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Tarefa para deletar");
        tarefa.setStatus("PENDENTE");
        Tarefa salva = tarefaRepository.save(tarefa);

        mockMvc.perform(delete("/api/tarefas/" + salva.getId()))
                .andExpect(status().isNoContent());
    }
}
