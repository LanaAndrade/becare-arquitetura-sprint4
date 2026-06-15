package br.com.careplus.becare.dto.request;

import br.com.careplus.becare.enums.Visibility;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Data
@Schema(description = "Dados para publicação de uma ação saudável")
public class PostRequest {

    @NotNull(message = "O ID do usuário é obrigatório.")
    @Schema(description = "ID do beneficiário", example = "1")
    private Long userId;

    @NotNull(message = "O ID do pilar é obrigatório.")
    @Schema(description = "ID do pilar de bem-estar", example = "3")
    private Long pillarId;

    @NotBlank(message = "A descrição é obrigatória.")
    @Size(min = 5, max = 500, message = "A descrição deve ter entre 5 e 500 caracteres.")
    @Schema(description = "Descrição da ação saudável praticada", example = "Tomei 2 litros de água hoje!")
    private String description;

    @URL(message = "A URL da mídia é inválida.")
    @Schema(description = "URL de imagem ou vídeo opcional", example = "https://example.com/foto.jpg")
    private String mediaUrl;

    @Schema(description = "Visibilidade do post", example = "PUBLIC", defaultValue = "PUBLIC")
    private Visibility visibility = Visibility.PUBLIC;
}
