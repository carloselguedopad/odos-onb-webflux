package co.com.odos.onboarding.usecase.user;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetAllUsersUseCase {

    private final UserRepository userRepository;

    public Flux<User> execute() {
        return userRepository.findAll();
    }
}
