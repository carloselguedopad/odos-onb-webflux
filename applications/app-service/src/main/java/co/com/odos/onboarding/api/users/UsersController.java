package co.com.odos.onboarding.api.users;

import co.com.odos.onboarding.api.users.dto.UserResponse;
import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.usecase.user.CreateUserUseCase;
import co.com.odos.onboarding.usecase.user.GetAllUsersUseCase;
import co.com.odos.onboarding.usecase.user.GetUserByIdUseCase;
import co.com.odos.onboarding.usecase.user.GetUsersByNameUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsersController {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserByIdUseCase getUserByIdUseCase;
    private final GetAllUsersUseCase getAllUsersUseCase;
    private final GetUsersByNameUseCase getUsersByNameUseCase;

    // POST /users/{id}  -> crea el usuario a partir de reqres.in y lo guarda si no existe
    @PostMapping("/{id}")
    public Mono<UserResponse> createUser(@PathVariable Integer id) {
        return createUserUseCase.execute(id)
                .map(this::toResponse);
    }

    // GET /users/{id}  -> consulta por id (con cache)
    @GetMapping("/{id}")
    public Mono<UserResponse> getUserById(@PathVariable Integer id) {
        return getUserByIdUseCase.execute(id)
                .map(this::toResponse);
    }

    // GET /users  ó  GET /users?name=algo
    @GetMapping
    public Flux<UserResponse> getUsers(@RequestParam(required = false) String name) {

        if (name != null && !name.isBlank()) {
            return getUsersByNameUseCase.execute(name)
                    .map(this::toResponse);
        }

        return getAllUsersUseCase.execute()
                .map(this::toResponse);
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
