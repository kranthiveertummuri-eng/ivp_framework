package utils.wsc;

import com.sforce.soap.partner.Connector;
import com.sforce.soap.partner.PartnerConnection;
import com.sforce.soap.partner.SaveResult;
import com.sforce.soap.partner.sobject.SObject;
import com.sforce.ws.ConnectionException;
import com.sforce.ws.ConnectorConfig;
import data.SystemProperties;
import lombok.extern.java.Log;
import data.enums.AppUser;

import java.util.HashMap;
import java.util.List;

@Log
public class WSC {

    private static ThreadLocal<HashMap<AppUser, PartnerConnection>> apiConnections = ThreadLocal.withInitial(HashMap::new);
    private static HashMap<String, SObject[]> cache = new HashMap<>();

    private static String AUTH_ENDPOINT = "true".equals(SystemProperties.SANDBOX_ENV) ? "https://test.salesforce.com/services/Soap/u/54.0/" : "https://login.salesforce.com/services/Soap/u/54.0/";

    public static void update(SObject sObject, AppUser appUser) {
        try {
            getAPIConnectionForUser(appUser).update(new SObject[]{sObject});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static SaveResult[] create(SObject sObject, AppUser appUser) {
        try {
            return getAPIConnectionForUser(appUser).create(new SObject[]{sObject});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void delete(String ids, AppUser appUser) {
        try {
            getAPIConnectionForUser(appUser).delete(new String[]{ids});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void delete(List<String> ids, AppUser appUser) {
        try {
            getAPIConnectionForUser(appUser).delete(ids.toArray(new String[0]));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public static SObject[] queryAsCPSupervisor(String query) {
        return queryAsUser(query, AppUser.CASE_PROCESSING_SUPERVISOR);
    }

    @Deprecated
    public static SObject[] queryAsIntakeSupervisor(String query) {
        return queryAsUser(query, AppUser.CASE_INTAKE_US_SUPERVISOR);
    }

    public static SObject[] queryAsUser(String query, AppUser appUser) {
        int MAX_TRIES = 3;
        SObject[] sObjects = new SObject[0];
        for (int i = 0; i < MAX_TRIES; i++) {
            try {
                sObjects = getAPIConnectionForUser(appUser).query(query).getRecords();
                break;
            } catch (ConnectionException e) {
                if (i == MAX_TRIES) {
                    throw new IllegalStateException(e);
                }
                refreshConnectionForUser(appUser);
            }
        }
        return sObjects;
    }

    public static SObject[] queryAsUserCached(String query, AppUser appUser) {
        if (cache.containsKey(query)) {
            return cache.get(query);
        }
        SObject[] sObjects = queryAsUser(query, appUser);
        cache.put(query, sObjects);
        return sObjects;
    }

    private static PartnerConnection getAPIConnectionForUser(AppUser appUser) {
        if (apiConnections.get().get(appUser) == null) {
            ConnectorConfig connectorConfig = new ConnectorConfig();
            connectorConfig.setUsername(appUser.getUsername());
            connectorConfig.setPassword(appUser.getPassword());
            connectorConfig.setAuthEndpoint(AUTH_ENDPOINT);
            try {
                apiConnections.get().put(appUser, Connector.newConnection(connectorConfig));
            } catch (ConnectionException e) {
                throw new IllegalStateException(e);
            }
        }
        return apiConnections.get().get(appUser);
    }

    private static PartnerConnection refreshConnectionForUser(AppUser appUser) {
        ConnectorConfig connectorConfig = new ConnectorConfig();
        connectorConfig.setUsername(appUser.getUsername());
        connectorConfig.setPassword(appUser.getPassword());
        connectorConfig.setAuthEndpoint(AUTH_ENDPOINT);
        try {
            apiConnections.get().put(appUser, Connector.newConnection(connectorConfig));
        } catch (ConnectionException e) {
            throw new IllegalStateException(e);
        }
        return apiConnections.get().get(appUser);
    }

}
