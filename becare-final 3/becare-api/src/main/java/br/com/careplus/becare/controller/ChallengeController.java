package br.com.careplus.becare.controller;

import br.com.careplus.becare.dto.request.ChallengeRequest;
import br.com.careplus.becare.dto.response.ChallengeResponse;
import br.com.careplus.becare.service.interfaces.IChallengeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/challenges")
@RequiredArgsConstructor
@Tag(name = "Desafios", description = "Desafios colaborativos do BeCare")
@SecurityRequirement(name = "bearerAuth")
public class ChallengeController {

    private final IChallengeService challengeService;

    @PostMapping
    @Operation(summary = "Criar novo desafio colaborativo")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Desafio criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Data de término anterior à data de início"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Pilar não encontrado")
    })
    public ResponseEntity<ChallengeResponse> create(@Valid @RequestBody ChallengeRequest request) {
        ChallengeResponse response = challengeService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(response.getId()).toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    @Operation(summary = "Listar todos os desafios")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido")
    })
    public ResponseEntity<List<ChallengeResponse>> findAll() {
        return ResponseEntity.ok(challengeService.findAll());
    }

    @GetMapping("/active")
    @Operation(summary = "Listar desafios ativos")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista de desafios ativos"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido")
    })
    public ResponseEntity<List<ChallengeResponse>> findActive() {
        return ResponseEntity.ok(challengeService.findActive());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar desafio por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Desafio encontrado"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Desafio não encontrado")
    })
    public ResponseEntity<ChallengeResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(challengeService.findById(id));
    }

    @PostMapping("/{id}/join/{userId}")
    @Operation(summary = "Beneficiário entra em um desafio")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Participação confirmada"),
        @ApiResponse(responseCode = "400", description = "Desafio inativo ou usuário já inscrito"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Desafio ou usuário não encontrado")
    })
    public ResponseEntity<ChallengeResponse> join(
            @PathVariable Long id,
            @PathVariable Long userId) {
        return ResponseEntity.ok(challengeService.join(id, userId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Desativar desafio")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Desafio desativado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Desafio não encontrado")
    })
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        challengeService.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}
