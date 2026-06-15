package br.com.careplus.becare.service.interfaces;

import br.com.careplus.becare.dto.response.WeeklyReportResponse;

import java.util.List;

/**
 * Contrato de serviço para relatórios semanais.
 */
public interface IReportService {

    WeeklyReportResponse generateCurrentWeek(Long userId);

    List<WeeklyReportResponse> findByUser(Long userId);

    WeeklyReportResponse findById(Long id);
}
