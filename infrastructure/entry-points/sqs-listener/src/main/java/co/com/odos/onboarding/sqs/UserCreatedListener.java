package co.com.odos.onboarding.sqs;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.usecase.user.SaveUppercaseUserUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import io.awspring.cloud.sqs.annotation.SqsListener;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserCreatedListener {

    private final SaveUppercaseUserUseCase saveUppercaseUserUseCase;
    private final ObjectMapper mapper;

    @SqsListener("user-created-queue")
    public CompletableFuture<Void> onMessage(String message) {

        log.info("Mensaje recibido desde SQS: {}", message);

        return Mono.fromCallable(() -> mapper.readValue(message, User.class))
                .map(this::uppercase)
                .flatMap(user -> {
                    log.info("💾 Guardando usuario upper en Dynamo: {}", user);
                    return saveUppercaseUserUseCase.execute(user);
                })
                .doOnSuccess(v -> log.info("Usuario guardado en Dynamo correctamente"))
                .doOnError(e -> log.error("Error procesando mensaje SQS", e))
                .then()
                .toFuture();   // 👈 AQUÍ se vuelve CompletableFuture<Void>
    }

    private User uppercase(User user) {
        user.setFirstName(user.getFirstName().toUpperCase());
        user.setLastName(user.getLastName().toUpperCase());
        return user;
    }
}
