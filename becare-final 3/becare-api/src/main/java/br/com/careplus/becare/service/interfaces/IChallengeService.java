package br.com.careplus.becare.service.interfaces;

import br.com.careplus.becare.dto.request.ChallengeRequest;
import br.com.careplus.becare.dto.response.ChallengeResponse;

import java.util.List;

/**
 * Contrato de serviço para desafios colaborativos.
 */
public interface IChallengeService {

    ChallengeResponse create(ChallengeRequest request);

    List<ChallengeResponse> findAll();

    List<ChallengeResponse> findActive();

    ChallengeResponse findById(Long id);

    ChallengeResponse join(Long challengeId, Long userId);

    void deactivate(Long id);
}
