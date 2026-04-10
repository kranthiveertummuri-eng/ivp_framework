package box;

import lombok.extern.java.Log;
import okhttp3.*;
import org.apache.commons.lang3.RandomStringUtils;
import retrofit.RetrofitServiceGenerator;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static helpers.EnvironmentHelper.ENV;

@Log
public class BoxClient {
    private static final ThreadLocal<BoxApi> clients = new ThreadLocal<>();
    private static String BASE_URL = ENV.getEnv().contains("SIT") ? "https://ivpmschint.engval.ivp-nonprod-svcs.net/" : "https://ivpmschint.engdev.ivp-nonprod-svcs.net/";
    private static final ThreadLocal<BoxApiNew> clientsNew = new ThreadLocal<>();

    public static BoxApi getSession() {
        if (clients.get() == null) {
            clients.set(RetrofitServiceGenerator.createService(BoxApi.class, getOkHttpBuilder(), BASE_URL));
        }
        return clients.get();
    }

    public static BoxApiNew getSessionNew() {
        if (clients.get() == null) {
            clientsNew.set(RetrofitServiceGenerator.createService(BoxApiNew.class, getOkHttpBuilder(), BASE_URL));
        }
        return clientsNew.get();
    }

    private static OkHttpClient.Builder getOkHttpBuilder() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.connectTimeout(60, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .readTimeout(40, TimeUnit.SECONDS)
                .connectionPool(new ConnectionPool(0, 5, TimeUnit.MINUTES))
                .protocols(List.of(Protocol.HTTP_1_1))
                .addInterceptor(chain -> {
                    String tid = RandomStringUtils.randomNumeric(7);
                    log.info("X-Ivp-Tid: " + tid);
                    Request request = chain.request().newBuilder()
                            .addHeader("Content-Type", "application/x-www-form-urlencoded")
                            .addHeader("Authorization", Credentials.basic(ENV.getClientId(), ENV.getClientSecret()))
                            .addHeader("X-Ivp-User-Id", ENV.getIvpUserId())
                            .addHeader("X-Ivp-User-Lang", "en")
                            .addHeader("X-Ivp-Pte-Code", ENV.getIvpPteCode())
                            .addHeader("X-Ivp-Tid", tid)
                            .build();
                    return chain.proceed(request);
                });
        return builder;
    }
}
