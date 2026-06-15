package br.com.careplus.becare.security;

import br.com.careplus.becare.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.*;

/**
 * Testes unitários do {@link JwtService} – geração e validação de tokens.
 */
class JwtServiceTest {

    private JwtService jwtService;
    private User userFixture;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        // Injeta valores que viriam do application.properties
        ReflectionTestUtils.setField(jwtService, "secret",
                "bEcArE-sUpErSeCrEtKeY-2025-SpRiNt4-FiAp-512bItS-xYzAbCdEfGhIjKlMnOpQrStUvWxYz");
        ReflectionTestUtils.setField(jwtService, "expirationMs", 86400000L);

        userFixture = User.builder()
                .id(1L)
                .name("Beatriz")
                .email("bia@becare.com")
                .passwordHash("hash")
                .role("ROLE_USER")
                .active(true)
                .birthDate(LocalDate.of(2000, 1, 1))
                .build();
    }

    @Test
    @DisplayName("generateToken – deve gerar token não nulo")
    void generateToken_deveGerarTokenNaoNulo() {
        String token = jwtService.generateToken(userFixture);
        assertThat(token).isNotBlank();
    }

    @Test
    @DisplayName("extractUsername – deve retornar e-mail do subject")
    void extractUsername_deveRetornarEmail() {
        String token = jwtService.generateToken(userFixture);
        String username = jwtService.extractUsername(token);
        assertThat(username).isEqualTo("bia@becare.com");
    }

    @Test
    @DisplayName("isTokenValid – token gerado deve ser válido para o mesmo usuário")
    void isTokenValid_tokenValido() {
        String token = jwtService.generateToken(userFixture);
        assertThat(jwtService.isTokenValid(token, userFixture)).isTrue();
    }

    @Test
    @DisplayName("isTokenValid – token de outro usuário deve ser inválido")
    void isTokenValid_outroUsuario_invalido() {
        String token = jwtService.generateToken(userFixture);

        User outro = User.builder()
                .email("outro@becare.com")
                .passwordHash("x")
                .role("ROLE_USER")
                .active(true)
                .birthDate(LocalDate.of(1990, 1, 1))
                .build();

        assertThat(jwtService.isTokenValid(token, outro)).isFalse();
    }

    @Test
    @DisplayName("isTokenValid – token expirado deve ser inválido")
    void isTokenValid_tokenExpirado_invalido() {
        // Token com expiração negativa (já expirou)
        ReflectionTestUtils.setField(jwtService, "expirationMs", -1000L);
        String expiredToken = jwtService.generateToken(userFixture);

        assertThatThrownBy(() -> jwtService.isTokenValid(expiredToken, userFixture))
                .isInstanceOf(Exception.class);
    }
}
