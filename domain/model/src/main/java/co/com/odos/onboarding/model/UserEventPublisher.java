package co.com.odos.onboarding.model;

import co.com.odos.onboarding.model.User;
import reactor.core.publisher.Mono;

public interface UserEventPublisher {

    Mono<Void> publishUserCreated(User user);
}
