package br.com.careplus.becare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "Credenciais de login")
public class LoginRequest {

    @NotBlank @Email
    @Schema(description = "E-mail cadastrado", example = "ana@becare.com")
    private String email;

    @NotBlank
    @Schema(description = "Senha do beneficiário", example = "senha123")
    private String password;
}
