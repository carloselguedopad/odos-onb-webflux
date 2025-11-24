package co.com.odos.onboarding.model.gateways;

import co.com.odos.onboarding.model.User;
import reactor.core.publisher.Mono;

public interface ExternalUserClient {

    /**
     * Obtiene un usuario desde la API externa (reqres.in) por id.
     */
    Mono<User> getUserById(Integer id);
}
