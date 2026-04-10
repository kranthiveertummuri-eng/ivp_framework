package data.models.token.response;

import lombok.Getter;
import lombok.Setter;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Setter
@Getter
@Root(name = "result")
public class Result {
    @Element(name = "sessionId")
    String sessionId;
    @Element(name = "metadataServerUrl")
    String metadataServerUrl;
    @Element(name = "passwordExpired")
    boolean passwordExpired;
    @Element(name = "sandbox")
    boolean sandbox;
    @Element(name = "serverUrl")
    String serverUrl;
    @Element(name = "userId")
    String userId;
    @Element(name = "userInfo")
    UserInfo userInfo;
}
