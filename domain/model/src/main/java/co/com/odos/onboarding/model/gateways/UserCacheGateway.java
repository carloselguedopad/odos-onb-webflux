package co.com.odos.onboarding.model.gateways;

import co.com.odos.onboarding.model.User;
import reactor.core.publisher.Mono;

public interface UserCacheGateway {

    Mono<User> getById(Integer id);

    Mono<User> put(User user);

    Mono<Void> evictById(Integer id);
}
