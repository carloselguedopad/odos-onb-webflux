package co.com.odos.onboarding.sqs;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.usecase.user.SaveUppercaseUserUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
@RequiredArgsConstructor
public class UserCreatedListener {

    private final SaveUppercaseUserUseCase saveUppercaseUserUseCase;
    private final ObjectMapper mapper;

    @SqsListener("user-created-queue")
    public Mono<Void> onMessage(String message) {
        return Mono.fromCallable(() -> mapper.readValue(message, User.class))
                .map(this::uppercase)
                .flatMap(saveUppercaseUserUseCase::execute)
                .then();
    }

    private User uppercase(User user) {
        user.setFirstName(user.getFirstName().toUpperCase());
        user.setLastName(user.getLastName().toUpperCase());
        return user;
    }
}
