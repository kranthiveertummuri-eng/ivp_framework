package userpassverification;

import com.sforce.soap.partner.Connector;
import com.sforce.ws.ConnectionException;
import com.sforce.ws.ConnectorConfig;
import lombok.extern.java.Log;

@Log
public class SfWebConnector {

    private static String AUTH_ENDPOINT = "https://login.salesforce.com/services/Soap/u/54.0/";

    public static void getAPIConnectionForUser(String username, String password) {
        ConnectorConfig connectorConfig = new ConnectorConfig();
        connectorConfig.setUsername(username);
        connectorConfig.setPassword(password);
        connectorConfig.setAuthEndpoint(AUTH_ENDPOINT);
        try {
            Connector.newConnection(connectorConfig);
        } catch (ConnectionException e) {
            throw new IllegalStateException(e);
        }
    }

}


