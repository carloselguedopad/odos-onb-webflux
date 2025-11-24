package co.com.odos.onboarding.config;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.UserEventPublisher;
import co.com.odos.onboarding.model.gateways.ExternalUserClient;
import co.com.odos.onboarding.model.gateways.UserCacheGateway;
import co.com.odos.onboarding.model.gateways.UserRepository;
import co.com.odos.onboarding.model.gateways.UserUppercaseRepository;
import co.com.odos.onboarding.usecase.user.CreateUserUseCase;
import co.com.odos.onboarding.usecase.user.GetAllUsersUseCase;
import co.com.odos.onboarding.usecase.user.GetUserByIdUseCase;
import co.com.odos.onboarding.usecase.user.GetUsersByNameUseCase;
import co.com.odos.onboarding.usecase.user.SaveUppercaseUserUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(
        classes = {
                UseCasesConfig.class,              
                UseCasesConfigTest.TestConfig.class
        }
)
class UseCasesConfigTest {

    @Autowired
    private CreateUserUseCase createUserUseCase;

    @Autowired
    private GetUserByIdUseCase getUserByIdUseCase;

    @Autowired
    private GetAllUsersUseCase getAllUsersUseCase;

    @Autowired
    private GetUsersByNameUseCase getUsersByNameUseCase;

    @Autowired
    private SaveUppercaseUserUseCase saveUppercaseUserUseCase;

    @Test
    void testUseCaseBeansExist() {
        assertNotNull(createUserUseCase);
        assertNotNull(getUserByIdUseCase);
        assertNotNull(getAllUsersUseCase);
        assertNotNull(getUsersByNameUseCase);
        assertNotNull(saveUppercaseUserUseCase);
    }

    @TestConfiguration
    static class TestConfig {

        // ---- Stub de UserRepository ----
        @Bean
        public UserRepository userRepository() {
            return new UserRepository() {
                @Override
                public Mono<User> save(User user) {
                    return Mono.just(user);
                }

                @Override
                public Mono<User> findById(Integer id) {
                    return Mono.empty();
                }

                @Override
                public Flux<User> findAll() {
                    return Flux.empty();
                }

                @Override
                public Flux<User> findByName(String name) {
                    return Flux.empty();
                }

                @Override
                public Mono<User> findByExternalId(Integer externalId) {
                    return Mono.empty();
                }
            };
        }

        // ---- Stub de ExternalUserClient ----
        @Bean
        public ExternalUserClient externalUserClient() {
            return id -> Mono.empty();
        }

        // ---- Stub de UserCacheGateway ----
        @Bean
        public UserCacheGateway userCacheGateway() {
            return new UserCacheGateway() {
                @Override
                public Mono<User> getById(Integer id) {
                    return Mono.empty();
                }

                @Override
                public Mono<User> put(User user) {
                    return Mono.just(user);
                }

                @Override
                public Mono<Void> evictById(Integer id) {
                    return Mono.empty();
                }
            };
        }

        @Bean
        public UserEventPublisher userEventPublisher() {
            return user -> Mono.empty();
        }

        @Bean
        public UserUppercaseRepository userUppercaseRepository() {
            return user -> Mono.just(user);
        }
    }
}
