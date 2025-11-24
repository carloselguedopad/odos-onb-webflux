package co.com.odos.onboarding.model.gateways;

import co.com.odos.onboarding.model.UppercaseUserDocument;
import reactor.core.publisher.Mono;

public interface UppercaseUserRepository {
    Mono<UppercaseUserDocument> save(UppercaseUserDocument user);
}
