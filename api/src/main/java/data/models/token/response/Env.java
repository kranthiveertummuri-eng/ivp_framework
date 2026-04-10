package data.models.token.response;

import lombok.Getter;
import lombok.Setter;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.NamespaceList;
import org.simpleframework.xml.Root;

@Setter
@Getter
@Root(name = "env:Envelope")
@NamespaceList({
        @Namespace(reference = "http://schemas.xmlsoap.org/soap/envelope/", prefix = "soapenv"),
        @Namespace(reference = "urn:partner.soap.sforce.com", prefix = "xsi"),
        @Namespace(reference = "http://www.w3.org/2001/XMLSchema-instance", prefix = "xsi")
})
public class Env {
    @Element(name = "Body")
    ResponseBody body;
}
