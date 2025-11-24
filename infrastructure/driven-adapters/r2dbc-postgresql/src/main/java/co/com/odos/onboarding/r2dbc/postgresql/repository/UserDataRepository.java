package co.com.odos.onboarding.r2dbc.postgresql.repository;

import co.com.odos.onboarding.r2dbc.postgresql.data.UserData;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserDataRepository extends ReactiveCrudRepository<UserData, Integer> {

    Flux<UserData> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);

    Mono<UserData> findByExternalId(Integer externalId);
}
