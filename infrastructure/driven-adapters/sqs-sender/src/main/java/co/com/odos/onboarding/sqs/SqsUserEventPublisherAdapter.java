package co.com.odos.onboarding.sqs;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.UserCreatedEvent;
import co.com.odos.onboarding.model.UserEventPublisher;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Component
@RequiredArgsConstructor
public class SqsUserEventPublisherAdapter implements UserEventPublisher {

    private final SqsAsyncClient sqsAsyncClient;
    private final ObjectMapper objectMapper;

    @Value("${app.queues.user-created-url}")
    private String queueUrl;

    @Override
    public Mono<Void> publishUserCreated(User user) {
        System.out.println("----------------carlospepe77");

        return Mono.fromCallable(() -> {
            UserCreatedEvent event = UserCreatedEvent.builder()
                    .id(user.getId())
                    .externalId(user.getExternalId())
                    .email(user.getEmail())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .avatar(user.getAvatar())
                    .build();
            return objectMapper.writeValueAsString(event);
        })
                .flatMap(json
                        -> Mono.fromFuture(
                        sqsAsyncClient.sendMessage(
                                SendMessageRequest.builder()
                                        .queueUrl(queueUrl)
                                        .messageBody(json)
                                        .build()
                        )
                )
                )
                .then();
    }
}
