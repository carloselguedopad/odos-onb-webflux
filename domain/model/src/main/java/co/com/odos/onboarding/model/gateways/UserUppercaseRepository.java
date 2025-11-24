package co.com.odos.onboarding.model.gateways;

import co.com.odos.onboarding.model.User;
import reactor.core.publisher.Mono;

public interface UserUppercaseRepository {

    Mono<User> save(User user);
}
