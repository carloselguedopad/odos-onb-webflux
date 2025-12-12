
package co.com.odos.onboarding.api;

import co.com.odos.onboarding.api.users.dto.UserResponse;
import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.usecase.user.CreateUserUseCase;
import co.com.odos.onboarding.usecase.user.GetAllUsersUseCase;
import co.com.odos.onboarding.usecase.user.GetUserByIdUseCase;
import co.com.odos.onboarding.usecase.user.GetUsersByNameUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class Handler {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserByIdUseCase getUserByIdUseCase;
    private final GetAllUsersUseCase getAllUsersUseCase;
    private final GetUsersByNameUseCase getUsersByNameUseCase;

    public Mono<ServerResponse> createUser(ServerRequest request) {
        Integer id = Integer.valueOf(request.pathVariable("id"));

        return createUserUseCase.execute(id)
                .map(this::toResponse)
                .flatMap(userResponse -> ServerResponse.ok().bodyValue(userResponse));
    }

    public Mono<ServerResponse> getUserById(ServerRequest request) {
        Integer id = Integer.valueOf(request.pathVariable("id"));

        return getUserByIdUseCase.execute(id)
                .map(this::toResponse)
                .flatMap(userResponse -> ServerResponse.ok().bodyValue(userResponse));
    }

    public Mono<ServerResponse> getUsers(ServerRequest request) {
        Optional<String> nameOpt = request.queryParam("name");

        Flux<User> usersFlux = nameOpt
                .filter(name -> !name.isBlank())
                .map(getUsersByNameUseCase::execute)
                .orElseGet(getAllUsersUseCase::execute);

        return ServerResponse.ok()
                .body(usersFlux.map(this::toResponse), UserResponse.class);
    }

    private UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .avatar(user.getAvatar())
                .build();
    }
}
