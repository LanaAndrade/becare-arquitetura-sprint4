package br.com.careplus.becare.dto.response;

import br.com.careplus.becare.enums.PillarType;
import br.com.careplus.becare.vo.PillarStats;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Schema(description = "Relatório semanal de bem-estar do beneficiário")
public class WeeklyReportResponse {

    @Schema(description = "ID do relatório", example = "7")
    private Long id;

    @Schema(description = "ID do beneficiário", example = "1")
    private Long userId;

    @Schema(description = "Nome do beneficiário", example = "Ana Lima")
    private String userName;

    @Schema(description = "Início da semana do relatório", example = "2025-06-09")
    private LocalDate weekStart;

    @Schema(description = "Fim da semana do relatório", example = "2025-06-15")
    private LocalDate weekEnd;

    @Schema(description = "Total de posts publicados na semana", example = "5")
    private int totalPosts;

    @Schema(description = "Pilar com mais atividades na semana", example = "HYDRATION")
    private PillarType topPillar;

    @Schema(description = "Mensagem de destaque personalizada", example = "Você superou sua meta de hidratação esta semana!")
    private String highlightMsg;

    @Schema(description = "Sugestão de melhoria para a próxima semana", example = "Que tal incluir mais atividade física?")
    private String suggestionMsg;

    @Schema(description = "Indica se o relatório foi enviado via WhatsApp", example = "false")
    private Boolean sentWhatsapp;

    @Schema(description = "Detalhamento de posts por pilar de bem-estar")
    private List<PillarStats> pillarBreakdown;

    @Schema(description = "Data e hora de geração do relatório", example = "2025-06-15T23:59:00")
    private LocalDateTime createdAt;
}
