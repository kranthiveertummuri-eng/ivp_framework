package data.models.token;

import lombok.Builder;
import lombok.Data;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Builder
@Data
@Root(name = "n1:login")
public class Login {
    @Element(name = "n1:username")
    String username;

    @Element(name = "n1:password")
    String password;
}
