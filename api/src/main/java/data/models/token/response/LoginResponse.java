package data.models.token.response;

import lombok.Getter;
import lombok.Setter;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Setter
@Getter
@Root(name = "loginResponse")
public class LoginResponse {
    @Element(name = "result")
    Result result;
}
