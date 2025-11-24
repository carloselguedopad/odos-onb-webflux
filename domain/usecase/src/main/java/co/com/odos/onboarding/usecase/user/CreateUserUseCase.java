package co.com.odos.onboarding.usecase.user;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.exception.UserNotFoundException;
import co.com.odos.onboarding.model.gateways.ExternalUserClient;
import co.com.odos.onboarding.model.gateways.UserRepository;
import co.com.odos.onboarding.model.UserEventPublisher;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final ExternalUserClient externalUserClient;
    private final UserEventPublisher userEventPublisher;

    public Mono<User> execute(Integer id) {

        return userRepository.findByExternalId(id)
                .switchIfEmpty(
                        externalUserClient.getUserById(id)
                                .switchIfEmpty(Mono.error(new UserNotFoundException(id)))
                                .flatMap(externalUser
                                        -> userRepository.save(
                                        User.builder()
                                                .id(null)
                                                .externalId(id)
                                                .email(externalUser.getEmail())
                                                .firstName(externalUser.getFirstName())
                                                .lastName(externalUser.getLastName())
                                                .avatar(externalUser.getAvatar())
                                                .build()
                                )
                                )
                                .flatMap(savedUser
                                        -> userEventPublisher.publishUserCreated(savedUser)
                                        .onErrorResume(e -> {

                                            return Mono.empty();
                                        })
                                        .thenReturn(savedUser)
                                )
                );
    }
}
