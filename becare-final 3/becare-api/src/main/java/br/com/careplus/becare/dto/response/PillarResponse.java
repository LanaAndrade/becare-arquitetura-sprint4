package br.com.careplus.becare.dto.response;

import br.com.careplus.becare.enums.PillarType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Pilar de bem-estar do programa BeCare")
public class PillarResponse {

    @Schema(description = "ID do pilar", example = "3")
    private Long id;

    @Schema(description = "Nome do pilar", example = "Hidratação")
    private String name;

    @Schema(description = "Tipo do pilar (enum)", example = "HYDRATION")
    private PillarType type;

    @Schema(description = "Descrição do pilar de bem-estar", example = "Incentiva o consumo adequado de água ao longo do dia.")
    private String description;

    @Schema(description = "URL do ícone representativo do pilar", example = "https://cdn.becare.com/icons/hydration.svg")
    private String iconUrl;
}
