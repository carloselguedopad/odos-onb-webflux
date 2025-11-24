package co.com.odos.onboarding.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UserCreatedEvent {
    Integer id;         
    Integer externalId;
    String email;
    String firstName;
    String lastName;
    String avatar;
}
