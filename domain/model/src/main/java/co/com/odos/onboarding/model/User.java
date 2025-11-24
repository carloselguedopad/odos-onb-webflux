package co.com.odos.onboarding.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Integer id;
    private String email;
    private String firstName;
    private String lastName;
    private String avatar;
    private Integer externalId;

    public String getFullName() {
        return (firstName == null ? "" : firstName) + " "
                + (lastName == null ? "" : lastName);
    }
}