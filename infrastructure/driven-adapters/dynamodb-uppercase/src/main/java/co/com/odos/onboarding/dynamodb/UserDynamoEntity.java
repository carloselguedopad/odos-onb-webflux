package co.com.odos.onboarding.dynamodb;

import co.com.odos.onboarding.model.User;
import lombok.Data;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@DynamoDbBean
@Data
public class UserDynamoEntity {

    private Integer id;
    private Integer externalId;
    private String email;
    private String firstName;
    private String lastName;
    private String avatar;

    @DynamoDbPartitionKey
    public Integer getId() {
        return id;
    }

    public static UserDynamoEntity fromUser(User user) {
        UserDynamoEntity entity = new UserDynamoEntity();
        entity.setId(user.getId());
        entity.setExternalId(user.getExternalId());
        entity.setEmail(user.getEmail());
        entity.setFirstName(user.getFirstName());
        entity.setLastName(user.getLastName());
        entity.setAvatar(user.getAvatar());
        return entity;
    }
}
