package co.com.odos.onboarding.usecase.user;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.gateways.UserUppercaseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class SaveUppercaseUserUseCase {

    private final UserUppercaseRepository repository;

    public Mono<Void> execute(User user) {
        return repository.save(user).then();
    }
}
