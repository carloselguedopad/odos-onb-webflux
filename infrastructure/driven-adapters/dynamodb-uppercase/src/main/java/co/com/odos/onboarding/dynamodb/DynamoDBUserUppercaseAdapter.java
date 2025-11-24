package co.com.odos.onboarding.dynamodb;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.gateways.UserUppercaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.*;
import software.amazon.awssdk.enhanced.dynamodb.model.PutItemEnhancedRequest;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;

import jakarta.annotation.PostConstruct;

@Component
@RequiredArgsConstructor
public class DynamoDBUserUppercaseAdapter implements UserUppercaseRepository {

    private final DynamoDbAsyncClient dynamoClient;

    private DynamoDbEnhancedAsyncClient enhancedClient;
    private DynamoDbAsyncTable<UserDynamoEntity> table;

    @PostConstruct
    public void init() {

        this.enhancedClient = DynamoDbEnhancedAsyncClient.builder()
                .dynamoDbClient(dynamoClient)
                .build();

        this.table = enhancedClient.table(
                "users-uppercase",
                TableSchema.fromBean(UserDynamoEntity.class)
        );
    }

    @Override
    public Mono<User> save(User user) {
        UserDynamoEntity entity = UserDynamoEntity.fromUser(user);

        return Mono.fromFuture(
                table.putItem(
                        PutItemEnhancedRequest.builder(UserDynamoEntity.class)
                                .item(entity)
                                .build()
                )
        ).thenReturn(user);
    }
}
