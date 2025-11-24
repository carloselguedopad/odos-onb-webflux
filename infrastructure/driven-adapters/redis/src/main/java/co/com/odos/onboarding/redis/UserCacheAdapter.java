package co.com.odos.onboarding.redis;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.gateways.UserCacheGateway;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import reactor.core.publisher.Mono;
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class UserCacheAdapter implements UserCacheGateway {

    private static final String KEY_PREFIX = "user:";

    private final ReactiveStringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<User> getById(Integer id) {
        String key = buildKey(id);
        return redisTemplate.opsForValue()
                .get(key)
                .flatMap(json -> {
                    try {
                        User user = objectMapper.readValue(json, User.class);
                        return Mono.just(user);
                    } catch (Exception e) {
                        return Mono.error(e);
                    }
                });
    }

    @Override
    public Mono<User> put(User user) {
        if (user == null || user.getId() == null) {
            return Mono.empty();
        }
        String key = buildKey(user.getId());
        try {
            String json = objectMapper.writeValueAsString(user);
            return redisTemplate.opsForValue()
                    .set(key, json, Duration.ofMinutes(5))
                    .flatMap(ok -> ok ? Mono.just(user) : Mono.empty());
        } catch (JsonProcessingException e) {
            return Mono.error(e);
        }
    }

    @Override
    public Mono<Void> evictById(Integer id) {
        String key = buildKey(id);
        return redisTemplate.opsForValue()
                .delete(key)
                .then();
    }

    private String buildKey(Integer id) {
        return KEY_PREFIX + id;
    }
}
