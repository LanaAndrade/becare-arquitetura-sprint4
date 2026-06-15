package br.com.careplus.becare.service.interfaces;

import br.com.careplus.becare.dto.request.ModerationRequest;
import br.com.careplus.becare.dto.request.PostRequest;
import br.com.careplus.becare.dto.response.PostResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Contrato de serviço para publicação e moderação de posts.
 */
public interface IPostService {

    PostResponse create(PostRequest request);

    PostResponse findById(Long id);

    /** Feed público: posts aprovados paginados. */
    Page<PostResponse> findFeed(Pageable pageable);

    List<PostResponse> findByUser(Long userId);

    PostResponse moderate(Long postId, ModerationRequest request);

    void delete(Long id);
}
