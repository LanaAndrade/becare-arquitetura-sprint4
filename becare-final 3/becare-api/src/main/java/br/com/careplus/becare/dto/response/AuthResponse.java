package br.com.careplus.becare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data @Builder
@Schema(description = "Resposta de autenticação com token JWT")
public class AuthResponse {

    @Schema(description = "Token JWT para uso no header Authorization", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    @Schema(description = "Tipo do token", example = "Bearer")
    private String tokenType;

    @Schema(description = "Tempo de expiração em milissegundos", example = "86400000")
    private Long expiresIn;

    @Schema(description = "E-mail do beneficiário autenticado", example = "ana@becare.com")
    private String email;

    @Schema(description = "Nome do beneficiário", example = "Ana Lima")
    private String name;
}
