package br.com.careplus.becare.dto.response;

import br.com.careplus.becare.enums.PostStatus;
import br.com.careplus.becare.enums.Visibility;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/** DTO de resposta com dados de um post. */
@Data
@Builder
@Schema(description = "Ação saudável publicada no feed do BeCare")
public class PostResponse {

    @Schema(description = "ID do post", example = "10")
    private Long id;

    @Schema(description = "ID do beneficiário autor", example = "1")
    private Long userId;

    @Schema(description = "Nome do beneficiário autor", example = "Ana Lima")
    private String userName;

    @Schema(description = "ID do pilar de bem-estar relacionado", example = "3")
    private Long pillarId;

    @Schema(description = "Nome do pilar de bem-estar", example = "Hidratação")
    private String pillarName;

    @Schema(description = "Descrição da ação saudável praticada", example = "Tomei 2 litros de água hoje!")
    private String description;

    @Schema(description = "URL de mídia opcional (imagem ou vídeo)", example = "https://example.com/foto.jpg")
    private String mediaUrl;

    @Schema(description = "Status de moderação do post", example = "PENDING")
    private PostStatus status;

    @Schema(description = "Nota do moderador (preenchida após moderação)", example = "Conteúdo aprovado.")
    private String moderationNote;

    @Schema(description = "Visibilidade do post", example = "PUBLIC")
    private Visibility visibility;

    @Schema(description = "Data e hora de criação do post", example = "2025-06-15T09:00:00")
    private LocalDateTime createdAt;
}
