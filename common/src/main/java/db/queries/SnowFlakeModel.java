package db.queries;


import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Builder
@Data
@EqualsAndHashCode
@ToString
public class SnowFlakeModel {
    String userName;
    String password;
    String role;
    String warehouse;
    String dbName;
    String schemaType;

}
