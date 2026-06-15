package br.com.careplus.becare.controller;

import br.com.careplus.becare.dto.response.PillarResponse;
import br.com.careplus.becare.service.PillarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints públicos dos 7 Pilares de bem-estar do BeCare.
 * Não requer autenticação.
 */
@RestController
@RequestMapping("/api/v1/pillars")
@RequiredArgsConstructor
@Tag(name = "Pilares", description = "Os 7 Pilares de bem-estar do BeCare (endpoint público)")
public class PillarController {

    private final PillarService pillarService;

    @GetMapping
    @Operation(summary = "Listar todos os pilares", description = "Endpoint público. Retorna os 7 pilares de bem-estar.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista de pilares retornada com sucesso")
    })
    public ResponseEntity<List<PillarResponse>> findAll() {
        return ResponseEntity.ok(pillarService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pilar por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pilar encontrado"),
        @ApiResponse(responseCode = "404", description = "Pilar não encontrado")
    })
    public ResponseEntity<PillarResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pillarService.findById(id));
    }
}
