package salesforce;


import data.enums.caseintake.UserType;
import lombok.extern.java.Log;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import repository.token.TokenConsumer;
import retrofit.RetrofitServiceGenerator;

import java.util.HashMap;
import java.util.Map;

import static helpers.EnvironmentHelper.ENV;

@Log
public class SalesforceClient {
    private static ThreadLocal<SalesforceApi> client = new ThreadLocal<>();
    private static ThreadLocal<Map<UserType, SalesforceApi>> salesforceClients = ThreadLocal.withInitial(HashMap::new);

    public static SalesforceApi getAdmin() {
        return getClientForUser(UserType.ADMIN);
    }

    public static SalesforceApi getCPUser() {
        return getClientForUser(UserType.CP_USER);
    }

    public static SalesforceApi getStandardUser() {
        return getClientForUser(UserType.STANDARD_USER);
    }
    public static SalesforceApi getJpStandardUser() {
        return getClientForUser(UserType.JP_USER);
    }

    public static SalesforceApi getClientForUser(UserType userType) {
        if (!salesforceClients.get().containsKey(userType)) {
            salesforceClients.get().put(userType, RetrofitServiceGenerator.createService(SalesforceApi.class, getOkHttpBuilder(userType), ENV.getEnvUrl()));
        }
        return salesforceClients.get().get(userType);
    }

    public static SalesforceApi getClient() {
        if (client.get() == null) {
            client.set(RetrofitServiceGenerator.createService(SalesforceApi.class, getOkHttpBuilderSoap()));
        }
        return client.get();
    }

    public static SalesforceApi getTokenByUser() {
        return RetrofitServiceGenerator.createService(SalesforceApi.class, getOkHttpBuilderSoap());
    }

    public static void clearClients() {
        client.remove();
        salesforceClients.remove();
    }

    private static OkHttpClient.Builder getOkHttpBuilder(UserType userType) {
        final String TOKEN = TokenConsumer.getAccessToken(userType);
        if (TOKEN == null) {
            throw new IllegalArgumentException("Bearer token must not be null");
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();

        String credentials = "Bearer " + TOKEN;

        builder.addInterceptor(chain -> {
            Request request = chain.request().newBuilder()
                    .header("Authorization", credentials)
                    .build();
            return chain.proceed(request);
        });
        return builder;
    }

    private static OkHttpClient.Builder getOkHttpBuilderSoap() {

        OkHttpClient.Builder builder = new OkHttpClient.Builder();

        builder.addInterceptor(chain -> {
            Request request = chain.request().newBuilder()
                    .build();
            return chain.proceed(request);
        });
        return builder;
    }
}