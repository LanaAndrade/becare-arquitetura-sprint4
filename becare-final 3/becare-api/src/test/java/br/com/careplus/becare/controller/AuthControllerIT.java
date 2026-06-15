package br.com.careplus.becare.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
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
 * Testes de integração HTTP – endpoints de autenticação.
 *
 * <p>Usa {@link MockMvc} com contexto Spring completo e banco H2 em memória
 * para validar o ciclo completo: requisição HTTP → filtro JWT → controller → service → banco.</p>
 */
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class AuthControllerIT {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    // ── /register ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("POST /auth/register – deve retornar 200 e token JWT")
    void register_deveRetornar200EToken() throws Exception {
        var body = Map.of(
            "name",      "Ana Lima",
            "email",     "ana@becare.com",
            "cpf",       "123.456.789-00",
            "birthDate", "1995-06-15",
            "password",  "senha123"
        );

        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.token").isNotEmpty())
            .andExpect(jsonPath("$.tokenType").value("Bearer"))
            .andExpect(jsonPath("$.email").value("ana@becare.com"))
            .andExpect(jsonPath("$.name").value("Ana Lima"));
    }

    @Test
    @DisplayName("POST /auth/register – e-mail duplicado deve retornar 400")
    void register_emailDuplicado_deveRetornar400() throws Exception {
        var body = Map.of(
            "name",      "Ana Lima",
            "email",     "ana@becare.com",
            "cpf",       "123.456.789-00",
            "birthDate", "1995-06-15",
            "password",  "senha123"
        );

        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isOk());

        // Segunda tentativa com mesmo e-mail
        var body2 = Map.of(
            "name",      "Outro Nome",
            "email",     "ana@becare.com",
            "cpf",       "999.888.777-66",
            "birthDate", "1990-01-01",
            "password",  "outrasenha"
        );

        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body2)))
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /auth/register – payload inválido deve retornar 400")
    void register_payloadInvalido_deveRetornar400() throws Exception {
        // Sem senha e e-mail inválido
        var body = Map.of(
            "name",  "X",
            "email", "nao-e-email",
            "cpf",   "000"
        );

        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)))
            .andExpect(status().isBadRequest());
    }

    // ── /login ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("POST /auth/login – credenciais válidas devem retornar token")
    void login_credenciaisValidas_deveRetornarToken() throws Exception {
        // Registra primeiro
        var regBody = Map.of(
            "name",      "Carlos Souza",
            "email",     "carlos@becare.com",
            "cpf",       "111.222.333-44",
            "birthDate", "1990-03-20",
            "password",  "senha123"
        );
        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(regBody)))
            .andExpect(status().isOk());

        // Login
        var loginBody = Map.of("email", "carlos@becare.com", "password", "senha123");

        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginBody)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.token").isNotEmpty())
            .andExpect(jsonPath("$.email").value("carlos@becare.com"));
    }

    @Test
    @DisplayName("POST /auth/login – senha incorreta deve retornar 401")
    void login_senhaIncorreta_deveRetornar401() throws Exception {
        // Registra
        var regBody = Map.of(
            "name",      "Maria Santos",
            "email",     "maria@becare.com",
            "cpf",       "555.444.333-22",
            "birthDate", "1985-12-01",
            "password",  "correta123"
        );
        mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(regBody)))
            .andExpect(status().isOk());

        // Login com senha errada
        var loginBody = Map.of("email", "maria@becare.com", "password", "errada999");

        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginBody)))
            .andExpect(status().isUnauthorized());
    }

    // ── Proteção JWT ──────────────────────────────────────────────────────────

    @Test
    @DisplayName("GET /users sem token deve retornar 403")
    void endpointProtegido_semToken_deveRetornar403() throws Exception {
        mockMvc.perform(get("/api/v1/users"))
            .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("GET /users com token válido deve retornar 200")
    void endpointProtegido_comToken_deveRetornar200() throws Exception {
        // Registra e obtém token
        var regBody = Map.of(
            "name",      "Beatriz Melo",
            "email",     "bia@becare.com",
            "cpf",       "777.666.555-44",
            "birthDate", "2000-07-07",
            "password",  "senha123"
        );
        MvcResult result = mockMvc.perform(post("/api/v1/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(regBody)))
            .andExpect(status().isOk())
            .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        String token = objectMapper.readTree(responseBody).get("token").asText();

        // Acessa endpoint protegido com Bearer token
        mockMvc.perform(get("/api/v1/users")
                .header("Authorization", "Bearer " + token))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(0))));
    }

    @Test
    @DisplayName("GET /pillars sem token deve retornar 200 (endpoint público)")
    void endpointPublico_semToken_deveRetornar200() throws Exception {
        mockMvc.perform(get("/api/v1/pillars"))
            .andExpect(status().isOk());
    }
}
