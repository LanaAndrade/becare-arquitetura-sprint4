package br.com.careplus.becare.controller;

import br.com.careplus.becare.dto.response.WeeklyReportResponse;
import br.com.careplus.becare.service.interfaces.IReportService;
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
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
@Tag(name = "Relatórios", description = "Relatórios semanais de bem-estar do BeCare")
@SecurityRequirement(name = "bearerAuth")
public class ReportController {

    private final IReportService reportService;

    @PostMapping("/generate/{userId}")
    @Operation(summary = "Gerar relatório semanal (semana atual)", description = "Gera ou recupera o relatório da semana corrente para o beneficiário.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Relatório gerado/retornado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<WeeklyReportResponse> generate(@PathVariable Long userId) {
        return ResponseEntity.ok(reportService.generateCurrentWeek(userId));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Histórico de relatórios de um beneficiário")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Histórico retornado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<List<WeeklyReportResponse>> findByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reportService.findByUser(userId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar relatório por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Relatório encontrado"),
        @ApiResponse(responseCode = "401", description = "Token JWT ausente ou inválido"),
        @ApiResponse(responseCode = "404", description = "Relatório não encontrado")
    })
    public ResponseEntity<WeeklyReportResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.findById(id));
    }
}
