package br.com.careplus.becare.controller;

import br.com.careplus.becare.dto.request.LoginRequest;
import br.com.careplus.becare.dto.request.RegisterRequest;
import br.com.careplus.becare.dto.response.AuthResponse;
import br.com.careplus.becare.service.interfaces.IAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints públicos de autenticação (registro e login).
 *
 * <p>Não requer Bearer token – rota liberada no {@code SecurityConfig}.</p>
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Registro e login de beneficiários")
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/register")
    @Operation(
        summary = "Registrar novo beneficiário",
        description = "Cria conta, criptografa senha com BCrypt e retorna JWT."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Cadastro realizado com sucesso; token JWT retornado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou e-mail/CPF já cadastrado"),
        @ApiResponse(responseCode = "422", description = "Violação de constraint de validação")
    })
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    @Operation(
        summary = "Login de beneficiário",
        description = "Autentica e-mail/senha e retorna JWT válido por 24 h."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Autenticação bem-sucedida; token JWT retornado"),
        @ApiResponse(responseCode = "401", description = "Credenciais inválidas"),
        @ApiResponse(responseCode = "400", description = "Campos obrigatórios ausentes")
    })
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
