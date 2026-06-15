package br.com.careplus.becare.controller;

import br.com.careplus.becare.dto.response.BadgeResponse;
import br.com.careplus.becare.enums.BadgeType;
import br.com.careplus.becare.service.interfaces.IBadgeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/badges")
@RequiredArgsConstructor
@Tag(name = "Insígnias", description = "Conquistas e gamificação do BeCare")
@SecurityRequirement(name = "bearerAuth")
public class BadgeController {

    private final IBadgeService badgeService;

    @PostMapping("/award/{userId}/{type}")
    @Operation(summary = "Conceder insígnia a um beneficiário", description = "Cada insígnia pode ser concedida apenas uma vez por usuário.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Insígnia concedida com sucesso"),
        @ApiResponse(responseCode = "400", description = "Usuário já possui esta insígnia"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<BadgeResponse> award(
            @PathVariable Long userId,
            @PathVariable BadgeType type) {
        return ResponseEntity.ok(badgeService.award(userId, type));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Listar insígnias de um beneficiário")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<List<BadgeResponse>> findByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(badgeService.findByUser(userId));
    }
}
