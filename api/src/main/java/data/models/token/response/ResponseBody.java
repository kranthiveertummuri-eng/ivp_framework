package data.models.token.response;

import lombok.Getter;
import lombok.Setter;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Setter
@Getter
@Root(name = "Body")
public class ResponseBody {
    @Element(name = "loginResponse")
    LoginResponse loginResponse;
}
