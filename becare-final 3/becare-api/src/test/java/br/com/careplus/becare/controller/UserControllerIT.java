package br.com.careplus.becare.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes de integração HTTP – endpoints de usuários.
 *
 * <p>Valida autenticação JWT e operações CRUD via requisições HTTP reais.</p>
 */
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class UserControllerIT {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    private String bearerToken;

    @BeforeEach
    void obterToken() throws Exception {
        var regBody = Map.of(
            "name",      "Admin Teste",
            "email",     "admin@becare.com",
            "cpf",       "000.111.222-33",
            "birthDate", "1990-01-01",
            "password",  "admin123"
        );
        MvcResult result = mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(regBody)))
            .andReturn();

        String token = objectMapper.readTree(result.getResponse().getContentAsString())
            .get("token").asText();
        bearerToken = "Bearer " + token;
    }

    @Test
    @DisplayName("POST /users – deve criar beneficiário e retornar 201")
    void create_deveRetornar201() throws Exception {
        var body = Map.of(
            "name",      "João Oliveira",
            "email",     "joao@becare.com",
            "cpf",       "123.456.789-00",
            "birthDate", "1992-05-10"
        );

        mockMvc.perform(post("/api/v1/users")
                .header("Authorization", bearerToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/api/v1/users/")))
            .andExpect(jsonPath("$.name").value("João Oliveira"))
            .andExpect(jsonPath("$.email").value("joao@becare.com"))
            .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    @DisplayName("GET /users/{id} – deve retornar beneficiário existente")
    void findById_deveRetornarUsuario() throws Exception {
        // Cria o usuário
        var body = Map.of(
            "name",      "Lucia Ferreira",
            "email",     "lucia@becare.com",
            "cpf",       "987.654.321-00",
            "birthDate", "1988-09-25"
        );
        MvcResult created = mockMvc.perform(post("/api/v1/users")
                .header("Authorization", bearerToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andReturn();

        Long id = objectMapper.readTree(created.getResponse().getContentAsString())
            .get("id").asLong();

        mockMvc.perform(get("/api/v1/users/{id}", id)
                .header("Authorization", bearerToken))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value("lucia@becare.com"));
    }

    @Test
    @DisplayName("GET /users/{id} – ID inexistente deve retornar 404")
    void findById_inexistente_deveRetornar404() throws Exception {
        mockMvc.perform(get("/api/v1/users/99999")
                .header("Authorization", bearerToken))
            .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /users/{id} – deve desativar e retornar 204")
    void deactivate_deveRetornar204() throws Exception {
        var body = Map.of(
            "name",      "Pedro Rocha",
            "email",     "pedro@becare.com",
            "cpf",       "444.555.666-77",
            "birthDate", "1995-03-15"
        );
        MvcResult created = mockMvc.perform(post("/api/v1/users")
                .header("Authorization", bearerToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andReturn();

        Long id = objectMapper.readTree(created.getResponse().getContentAsString())
            .get("id").asLong();

        mockMvc.perform(delete("/api/v1/users/{id}", id)
                .header("Authorization", bearerToken))
            .andExpect(status().isNoContent());

        // Verifica que está inativo
        mockMvc.perform(get("/api/v1/users/{id}", id)
                .header("Authorization", bearerToken))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.active").value(false));
    }
}
