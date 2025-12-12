package co.com.odos.onboarding.api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class RouterRestTest {

    private WebTestClient webTestClient;
    private Handler handler;

    @BeforeEach
    void setUp() {
        handler = Mockito.mock(Handler.class);

        when(handler.createUser(any(ServerRequest.class)))
                .thenReturn(ServerResponse.ok().bodyValue("created"));

        when(handler.getUserById(any(ServerRequest.class)))
                .thenReturn(ServerResponse.ok().bodyValue("one"));

        when(handler.getUsers(any(ServerRequest.class)))
                .thenReturn(ServerResponse.ok().bodyValue("list"));

        RouterFunction<ServerResponse> routes = new RouterRest().routerFunction(handler);
        webTestClient = WebTestClient.bindToRouterFunction(routes).build();
    }

    @Test
    void shouldRouteCreateUser() {
        webTestClient.post()
                .uri("/users/1")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void shouldRouteGetUserById() {
        webTestClient.get()
                .uri("/users/1")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void shouldRouteGetUsers() {
        webTestClient.get()
                .uri("/users")
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void shouldRouteGetUsersWithName() {
        webTestClient.get()
                .uri("/users?name=carlos")
                .exchange()
                .expectStatus().isOk();
    }
}
