package co.com.odos.onboarding.rest.reqres;

import co.com.odos.onboarding.model.User;
import co.com.odos.onboarding.model.gateways.ExternalUserClient;
import co.com.odos.onboarding.rest.reqres.dto.ReqresUserResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ReqresExternalUserClient implements ExternalUserClient {

    private final WebClient webClient;
    private final String apiKey;

    public ReqresExternalUserClient(
            @Value("${reqres.base-url:https://reqres.in/api}") String baseUrl,
            @Value("${reqres.api-key:reqres-free-v1}") String apiKey,
            WebClient.Builder webClientBuilder
    ) {
        this.apiKey = apiKey;
        this.webClient = webClientBuilder
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public Mono<User> getUserById(Integer id) {

        return webClient.get()
                .uri("/users/{id}", id)
                .header("x-api-key", apiKey) 
                .exchangeToMono(response -> {
                    HttpStatusCode status = response.statusCode();

                    if (status.is2xxSuccessful()) {
                        return response.bodyToMono(ReqresUserResponse.class);
                    }
                    if (status.is4xxClientError()) {
                        return Mono.empty();
                    }
                    return response.createException().flatMap(Mono::error);
                })
                .flatMap(resp -> {
                    if (resp == null || resp.getData() == null) {
                        return Mono.empty();
                    }
                    var data = resp.getData();
                    User user = User.builder()
                            .id(data.getId())
                            .email(data.getEmail())
                            .firstName(data.getFirstName())
                            .lastName(data.getLastName())
                            .avatar(data.getAvatar())
                            .build();
                    return Mono.just(user);
                });
    }
}
