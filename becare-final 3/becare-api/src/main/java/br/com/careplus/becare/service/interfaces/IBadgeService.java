package br.com.careplus.becare.service.interfaces;

import br.com.careplus.becare.dto.response.BadgeResponse;
import br.com.careplus.becare.enums.BadgeType;

import java.util.List;

/**
 * Contrato de serviço para concessão e consulta de insígnias.
 */
public interface IBadgeService {

    BadgeResponse award(Long userId, BadgeType type);

    List<BadgeResponse> findByUser(Long userId);
}
