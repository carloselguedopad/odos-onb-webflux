package co.com.odos.onboarding.usecase.user;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.exception.UserNotFoundException;
import co.com.odos.onboarding.model.gateways.UserCacheGateway;
import co.com.odos.onboarding.model.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetUserByIdUseCase {

    private final UserRepository userRepository;
    private final UserCacheGateway userCacheGateway;

    public Mono<User> execute(Integer id) {
        return userCacheGateway.getById(id)
                .switchIfEmpty(
                        userRepository.findById(id)
                                .flatMap(user ->
                                        userCacheGateway.put(user)
                                                .thenReturn(user)
                                )
                )
                .switchIfEmpty(Mono.error(new UserNotFoundException(id)));
    }
}
