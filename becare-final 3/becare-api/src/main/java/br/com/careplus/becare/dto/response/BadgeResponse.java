package br.com.careplus.becare.dto.response;

import br.com.careplus.becare.enums.BadgeType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Insígnia conquistada pelo beneficiário")
public class BadgeResponse {

    @Schema(description = "ID da insígnia", example = "1")
    private Long id;

    @Schema(description = "ID do beneficiário", example = "5")
    private Long userId;

    @Schema(description = "Nome do beneficiário", example = "Ana Lima")
    private String userName;

    @Schema(description = "Tipo da insígnia conquistada", example = "FIRST_POST")
    private BadgeType type;

    @Schema(description = "Descrição da conquista", example = "Primeiro post publicado no BeCare!")
    private String description;

    @Schema(description = "Data e hora em que a insígnia foi conquistada", example = "2025-06-15T08:00:00")
    private LocalDateTime earnedAt;
}
