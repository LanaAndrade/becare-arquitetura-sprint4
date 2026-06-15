package br.com.careplus.becare.service.interfaces;

import br.com.careplus.becare.dto.request.LoginRequest;
import br.com.careplus.becare.dto.request.RegisterRequest;
import br.com.careplus.becare.dto.response.AuthResponse;

/**
 * Contrato de serviço de autenticação (registro e login com JWT).
 */
public interface IAuthService {

    /** Registra novo beneficiário e retorna token JWT. */
    AuthResponse register(RegisterRequest request);

    /** Autentica credenciais e retorna token JWT. */
    AuthResponse login(LoginRequest request);
}
