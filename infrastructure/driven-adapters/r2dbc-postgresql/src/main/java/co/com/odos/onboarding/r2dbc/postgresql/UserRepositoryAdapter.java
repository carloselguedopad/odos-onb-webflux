package co.com.odos.onboarding.r2dbc.postgresql;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.gateways.UserRepository;
import co.com.odos.onboarding.r2dbc.postgresql.data.UserData;
import co.com.odos.onboarding.r2dbc.postgresql.repository.UserDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

    private final UserDataRepository repository;

    @Override
    public Mono<User> save(User user) {
        return repository.save(toData(user))
                .map(this::toDomain);
    }

    @Override
    public Mono<User> findById(Integer id) {
        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Flux<User> findAll() {
        return repository.findAll()
                .map(this::toDomain);
    }

    @Override
    public Flux<User> findByName(String name) {
        return repository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name)
                .map(this::toDomain);
    }

    @Override
    public Mono<User> findByExternalId(Integer externalId) {
        return repository.findByExternalId(externalId)
                .map(this::toDomain);
    }

    // ==========================
    //  Mappers
    // ==========================
    private User toDomain(UserData data) {
        if (data == null) {
            return null;
        }
        return User.builder()
                .id(data.getId())
                .externalId(data.getExternalId())
                .email(data.getEmail())
                .firstName(data.getFirstName())
                .lastName(data.getLastName())
                .avatar(data.getAvatar())
                .build();
    }

    private UserData toData(User user) {
        if (user == null) {
            return null;
        }
        return UserData.builder()
                .id(user.getId())
                .externalId(user.getExternalId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .avatar(user.getAvatar())
                .build();
    }
}
