package data.models.token;


import lombok.Builder;
import lombok.Data;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

@Builder
@Data
@Root(name = "env:Body", strict = false)
public class Body {
    @Element(name = "login")
    @Namespace(prefix = "n1", reference = "urn:partner.soap.sforce.com")
    Login login;
}
