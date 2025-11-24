package co.com.odos.onboarding.config;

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
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

    @Bean
    public CreateUserUseCase createUserUseCase(
            UserRepository userRepository,
            ExternalUserClient externalUserClient,
            UserEventPublisher userEventPublisher
    ) {
        return new CreateUserUseCase(userRepository, externalUserClient, userEventPublisher);
    }

    @Bean
    public GetUserByIdUseCase getUserByIdUseCase(
            UserRepository userRepository,
            UserCacheGateway userCacheGateway
    ) {
        return new GetUserByIdUseCase(userRepository, userCacheGateway);
    }

    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(UserRepository userRepository) {
        return new GetAllUsersUseCase(userRepository);
    }

    @Bean
    public GetUsersByNameUseCase getUsersByNameUseCase(UserRepository userRepository) {
        return new GetUsersByNameUseCase(userRepository);
    }

    @Bean
    public SaveUppercaseUserUseCase saveUppercaseUserUseCase(UserUppercaseRepository repository) {
        return new SaveUppercaseUserUseCase(repository);
    }
}
