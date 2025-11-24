package co.com.odos.onboarding.model.gateways;

import co.com.odos.onboarding.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {

    Mono<User> save(User user);

    Mono<User> findById(Integer id);

    Flux<User> findAll();

    Flux<User> findByName(String name);

    Mono<User> findByExternalId(Integer externalId);
}
