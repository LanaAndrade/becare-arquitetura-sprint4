package br.com.careplus.becare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Desafio colaborativo disponível na plataforma")
public class ChallengeResponse {

    @Schema(description = "ID do desafio", example = "1")
    private Long id;

    @Schema(description = "Título do desafio", example = "Desafio Hidratação Semanal")
    private String title;

    @Schema(description = "Descrição detalhada do desafio", example = "Tome pelo menos 2L de água por dia durante 7 dias.")
    private String description;

    @Schema(description = "ID do pilar de bem-estar relacionado", example = "3")
    private Long pillarId;

    @Schema(description = "Nome do pilar de bem-estar", example = "Hidratação")
    private String pillarName;

    @Schema(description = "Data de início do desafio", example = "2025-06-01")
    private LocalDate startDate;

    @Schema(description = "Data de término do desafio", example = "2025-06-30")
    private LocalDate endDate;

    @Schema(description = "Indica se o desafio está ativo", example = "true")
    private Boolean active;

    @Schema(description = "Número de participantes inscritos", example = "42")
    private int participantCount;

    @Schema(description = "Data e hora de criação do desafio", example = "2025-05-28T14:00:00")
    private LocalDateTime createdAt;
}
