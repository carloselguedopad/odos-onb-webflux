package co.com.odos.onboarding.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UppercaseUserDocument {

    String id;
    Integer externalId;
    String email;
    String firstName;
    String lastName;
    String avatar;
}
