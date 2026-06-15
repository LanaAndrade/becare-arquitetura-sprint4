package br.com.careplus.becare.service.interfaces;

import br.com.careplus.becare.dto.request.UserRequest;
import br.com.careplus.becare.dto.response.UserResponse;
import br.com.careplus.becare.entity.User;

import java.util.List;

/**
 * Contrato de serviço para gerenciamento de beneficiários.
 *
 * <p>Aplicação do princípio de Inversão de Dependência (SOLID – DIP):
 * controllers e outros serviços dependem desta abstração,
 * não da implementação concreta {@link br.com.careplus.becare.service.UserService}.</p>
 */
public interface IUserService {

    /** Cria um novo beneficiário. */
    UserResponse create(UserRequest request);

    /** Retorna um beneficiário pelo ID ou lança ResourceNotFoundException. */
    UserResponse findById(Long id);

    /** Retorna todos os beneficiários. */
    List<UserResponse> findAll();

    /** Atualiza dados do beneficiário. */
    UserResponse update(Long id, UserRequest request);

    /** Desativa (soft-delete) o beneficiário. */
    void deactivate(Long id);

    /** Retorna a entidade User ou lança ResourceNotFoundException — uso interno entre serviços. */
    User getOrThrow(Long id);
}
