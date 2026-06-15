package br.com.careplus.becare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Schema(description = "Dados para registro de novo beneficiário")
public class RegisterRequest {

    @NotBlank @Size(max = 150)
    @Schema(description = "Nome completo do beneficiário", example = "Ana Lima")
    private String name;

    @NotBlank @Email @Size(max = 200)
    @Schema(description = "E-mail de acesso (único no sistema)", example = "ana@becare.com")
    private String email;

    @NotBlank @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")
    @Schema(description = "CPF no formato 000.000.000-00", example = "123.456.789-00")
    private String cpf;

    @NotNull @Past
    @Schema(description = "Data de nascimento (deve ser no passado)", example = "1995-06-15")
    private LocalDate birthDate;

    @NotBlank @Size(min = 6, max = 100)
    @Schema(description = "Senha com no mínimo 6 caracteres", example = "senha123")
    private String password;
}
