package br.com.careplus.becare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** DTO de resposta com dados do usuário. */
@Data
@Builder
@Schema(description = "Dados do beneficiário retornados pela API")
public class UserResponse {

    @Schema(description = "ID do beneficiário", example = "1")
    private Long id;

    @Schema(description = "Nome completo", example = "Carlos Souza")
    private String name;

    @Schema(description = "E-mail do beneficiário", example = "carlos@becare.com")
    private String email;

    @Schema(description = "CPF no formato 000.000.000-00", example = "111.222.333-44")
    private String cpf;

    @Schema(description = "Data de nascimento", example = "1990-03-20")
    private LocalDate birthDate;

    @Schema(description = "Indica se o beneficiário está ativo", example = "true")
    private Boolean active;

    @Schema(description = "Data e hora de criação do cadastro", example = "2025-06-15T10:30:00")
    private LocalDateTime createdAt;
}
