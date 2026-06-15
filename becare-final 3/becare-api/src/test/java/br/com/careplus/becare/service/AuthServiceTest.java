package br.com.careplus.becare.service;

import br.com.careplus.becare.dto.request.LoginRequest;
import br.com.careplus.becare.dto.request.RegisterRequest;
import br.com.careplus.becare.dto.response.AuthResponse;
import br.com.careplus.becare.entity.User;
import br.com.careplus.becare.exception.BusinessException;
import br.com.careplus.becare.repository.UserRepository;
import br.com.careplus.becare.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Testes unitários do {@link AuthService}.
 */
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock UserRepository        userRepository;
    @Mock PasswordEncoder       passwordEncoder;
    @Mock JwtService            jwtService;
    @Mock AuthenticationManager authenticationManager;

    @InjectMocks AuthService authService;

    private User userFixture;

    @BeforeEach
    void setUp() {
        userFixture = User.builder()
                .id(1L)
                .name("Carlos Souza")
                .email("carlos@becare.com")
                .cpf("111.222.333-44")
                .birthDate(LocalDate.of(1990, 3, 20))
                .passwordHash("$2a$10$hashfake")
                .role("ROLE_USER")
                .active(true)
                .build();
    }

    // ── register ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("register – deve criar usuário e retornar AuthResponse com token")
    void register_deveRetornarToken() {
        RegisterRequest req = new RegisterRequest();
        req.setName("Carlos Souza");
        req.setEmail("carlos@becare.com");
        req.setCpf("111.222.333-44");
        req.setBirthDate(LocalDate.of(1990, 3, 20));
        req.setPassword("senha123");

        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.existsByCpf(anyString())).thenReturn(false);
        when(passwordEncoder.encode("senha123")).thenReturn("$2a$10$hashfake");
        when(userRepository.save(any())).thenReturn(userFixture);
        when(jwtService.generateToken(any())).thenReturn("jwt.token.aqui");
        when(jwtService.getExpirationMs()).thenReturn(86400000L);

        AuthResponse response = authService.register(req);

        assertThat(response.getToken()).isEqualTo("jwt.token.aqui");
        assertThat(response.getTokenType()).isEqualTo("Bearer");
        assertThat(response.getEmail()).isEqualTo("carlos@becare.com");
        verify(userRepository).save(any(User.class));
    }

    @Test
    @DisplayName("register – deve lançar BusinessException com e-mail duplicado")
    void register_emailDuplicado_lancaException() {
        RegisterRequest req = new RegisterRequest();
        req.setEmail("carlos@becare.com");
        req.setCpf("111.222.333-44");

        when(userRepository.existsByEmail("carlos@becare.com")).thenReturn(true);

        assertThatThrownBy(() -> authService.register(req))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("E-mail");

        verify(userRepository, never()).save(any());
    }

    // ── login ─────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("login – deve autenticar e retornar token")
    void login_deveRetornarToken() {
        LoginRequest req = new LoginRequest();
        req.setEmail("carlos@becare.com");
        req.setPassword("senha123");

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(null);
        when(userRepository.findByEmail("carlos@becare.com")).thenReturn(Optional.of(userFixture));
        when(jwtService.generateToken(userFixture)).thenReturn("jwt.token.login");
        when(jwtService.getExpirationMs()).thenReturn(86400000L);

        AuthResponse response = authService.login(req);

        assertThat(response.getToken()).isEqualTo("jwt.token.login");
        verify(authenticationManager).authenticate(any());
    }
}
