package co.com.odos.onboarding.usecase.user;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.exception.UserNotFoundException;
import co.com.odos.onboarding.model.gateways.ExternalUserClient;
import co.com.odos.onboarding.model.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final ExternalUserClient externalUserClient;

    public Mono<User> execute(Integer id) {

        // 1. Primero buscamos en la BD por el externalId (id de reqres)
        return userRepository.findByExternalId(id)
                // 2. Si existe en BD, simplemente lo retornamos (NO se actualiza)
                .switchIfEmpty(
                        // 3. Si no existe en BD, llamamos al API externo
                        externalUserClient.getUserById(id)
                                .switchIfEmpty(Mono.error(new UserNotFoundException(id)))
                                // 4. Lo guardamos en BD
                                .flatMap(externalUser ->
                                        userRepository.save(
                                                User.builder()
                                                        .id(null)              // deja que la BD lo genere
                                                        .externalId(id)        // ID externo de reqres
                                                        .email(externalUser.getEmail())
                                                        .firstName(externalUser.getFirstName())
                                                        .lastName(externalUser.getLastName())
                                                        .avatar(externalUser.getAvatar())
                                                        .build()
                                        )
                                )
                )
                .onErrorResume(e ->
                        Mono.error(new RuntimeException("Error creating user with id " + id, e))
                );
    }
}
