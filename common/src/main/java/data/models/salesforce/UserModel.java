package data.models.salesforce;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Builder
@Getter
@EqualsAndHashCode
@Deprecated
public class UserModel {
    private String username;
    private String password;
    private String userFullName;

    @Override
    public String toString() {
        return "UserModel{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", userFullName='" + userFullName + '\'' +
                '}';
    }
}
