package co.com.odos.onboarding.r2dbc.postgresql.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@Table("users")
public class UserData {

    @Id
    private Integer id;

    private String email;
    private String firstName;
    private String lastName;
    private String avatar;
    private Integer externalId;
}
