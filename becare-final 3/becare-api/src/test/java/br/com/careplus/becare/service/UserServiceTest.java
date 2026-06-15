package br.com.careplus.becare.service;

import br.com.careplus.becare.dto.request.UserRequest;
import br.com.careplus.becare.dto.response.UserResponse;
import br.com.careplus.becare.entity.User;
import br.com.careplus.becare.exception.BusinessException;
import br.com.careplus.becare.exception.ResourceNotFoundException;
import br.com.careplus.becare.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Testes unitários do {@link UserService} usando Mockito.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock   UserRepository userRepository;
    @InjectMocks UserService userService;

    private User userFixture;
    private UserRequest requestFixture;

    @BeforeEach
    void setUp() {
        userFixture = User.builder()
                .id(1L)
                .name("Ana Lima")
                .email("ana@becare.com")
                .cpf("123.456.789-00")
                .birthDate(LocalDate.of(1995, 6, 15))
                .active(true)
                .build();

        requestFixture = new UserRequest();
        requestFixture.setName("Ana Lima");
        requestFixture.setEmail("ana@becare.com");
        requestFixture.setCpf("123.456.789-00");
        requestFixture.setBirthDate(LocalDate.of(1995, 6, 15));
    }

    // ── create ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("create – deve salvar e retornar UserResponse")
    void create_deveRetornarUserResponse() {
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.existsByCpf(anyString())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(userFixture);

        UserResponse response = userService.create(requestFixture);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Ana Lima");
        assertThat(response.getActive()).isTrue();
        verify(userRepository).save(any(User.class));
    }

    @Test
    @DisplayName("create – deve lançar BusinessException com e-mail duplicado")
    void create_emailDuplicado_lancaBusinessException() {
        when(userRepository.existsByEmail("ana@becare.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(requestFixture))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("e-mail");

        verify(userRepository, never()).save(any());
    }

    @Test
    @DisplayName("create – deve lançar BusinessException com CPF duplicado")
    void create_cpfDuplicado_lancaBusinessException() {
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.existsByCpf("123.456.789-00")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(requestFixture))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("CPF");

        verify(userRepository, never()).save(any());
    }

    // ── findById ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("findById – deve retornar UserResponse quando usuário existe")
    void findById_usuarioExiste_retornaResponse() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(userFixture));

        UserResponse response = userService.findById(1L);

        assertThat(response.getEmail()).isEqualTo("ana@becare.com");
    }

    @Test
    @DisplayName("findById – deve lançar ResourceNotFoundException quando não existe")
    void findById_naoExiste_lancaException() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── findAll ───────────────────────────────────────────────────────────────

    @Test
    @DisplayName("findAll – deve retornar lista de usuários")
    void findAll_retornaLista() {
        when(userRepository.findAll()).thenReturn(List.of(userFixture));

        List<UserResponse> result = userService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("ana@becare.com");
    }

    // ── deactivate ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("deactivate – deve definir active=false e salvar")
    void deactivate_deveSalvarInativo() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(userFixture));
        when(userRepository.save(any())).thenReturn(userFixture);

        userService.deactivate(1L);

        assertThat(userFixture.getActive()).isFalse();
        verify(userRepository).save(userFixture);
    }
}
