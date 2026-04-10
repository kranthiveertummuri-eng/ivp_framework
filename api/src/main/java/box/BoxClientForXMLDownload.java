package box;

import okhttp3.*;
import org.apache.commons.lang3.RandomStringUtils;
import retrofit.RetrofitServiceGenerator;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static helpers.EnvironmentHelper.ENV;

public class BoxClientForXMLDownload {
    private static final ThreadLocal<BoxApi> clients = new ThreadLocal<>();
    private static String BASE_URL = ENV.getEnv().contains("SIT") ? "https://ivpmschint.engval.ivp-nonprod-svcs.net/" : "https://ivpmschint.engdev.ivp-nonprod-svcs.net/";

    public static BoxApi getSession() {
        if (clients.get() == null) {
            clients.set(RetrofitServiceGenerator.createServiceXMLParsor(BoxApi.class, getOkHttpBuilder(), BASE_URL));
        }
        return clients.get();
    }

    private static OkHttpClient.Builder getOkHttpBuilder() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();

        builder.connectTimeout(30, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .readTimeout(40, TimeUnit.SECONDS)
                .connectionPool(new ConnectionPool(0, 5, TimeUnit.MINUTES))
                .protocols(List.of(Protocol.HTTP_1_1))
                .addInterceptor(chain -> {
                    Request request = chain.request().newBuilder()
                            .addHeader("Authorization", Credentials.basic(ENV.getClientId(), ENV.getClientSecret()))
                            .addHeader("X-Ivp-User-Id", ENV.getIvpUserId())
                            .addHeader("X-Ivp-User-Lang", "en")
                            .addHeader("X-Ivp-Pte-Code", ENV.getIvpPteCode())
                            .addHeader("X-Ivp-Tid", RandomStringUtils.randomNumeric(6))
                            .build();
                    return chain.proceed(request);
                });
        return builder;
    }
}