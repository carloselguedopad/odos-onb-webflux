package co.com.odos.onboarding.usecase.user;

import co.com.odos.onboarding.model.UppercaseUserDocument;
import co.com.odos.onboarding.model.UserCreatedEvent;
import co.com.odos.onboarding.model.gateways.UppercaseUserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ProcessUserCreatedEventUseCase {

    private final UppercaseUserRepository uppercaseUserRepository;

    public Mono<Void> execute(UserCreatedEvent event) {

        UppercaseUserDocument doc = UppercaseUserDocument.builder()
                .id(event.getId().toString())
                .externalId(event.getExternalId())
                .email(event.getEmail() != null ? event.getEmail().toUpperCase() : null)
                .firstName(event.getFirstName() != null ? event.getFirstName().toUpperCase() : null)
                .lastName(event.getLastName() != null ? event.getLastName().toUpperCase() : null)
                .avatar(event.getAvatar())
                .build();

        return uppercaseUserRepository.save(doc).then();
    }
}
