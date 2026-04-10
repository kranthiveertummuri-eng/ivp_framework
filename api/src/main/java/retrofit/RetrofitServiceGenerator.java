package retrofit;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.okhttp3.AllureOkHttp3;
import lombok.extern.java.Log;
import okhttp3.*;
import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;
import org.simpleframework.xml.strategy.Strategy;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static helpers.EnvironmentHelper.ENV;

@Log
public class RetrofitServiceGenerator {
    private final static Strategy strategy = new AnnotationStrategy();
    private final static Serializer serializer = new Persister(strategy);

    private final static Converter.Factory JSON_CONVERTER =
            JacksonConverterFactory.create(
                    new ObjectMapper()
                            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false));

    public static <S> S createService(Class<S> serviceClass, OkHttpClient.Builder okHttpBuilder, String baseUrl) {
        final OkHttpClient client = addInterceptors(okHttpBuilder)
                .retryOnConnectionFailure(true)
                .readTimeout(20, TimeUnit.SECONDS)
                .connectionPool(new ConnectionPool(0, 5, TimeUnit.MINUTES))
                .protocols(List.of(Protocol.HTTP_1_1))
                .build();

        return new Retrofit.Builder()
                .client(client)
                .baseUrl(baseUrl)
                .addConverterFactory(JSON_CONVERTER)
                .build()
                .create(serviceClass);
    }

    public static <S> S createService(Class<S> serviceClass, OkHttpClient.Builder okHttpBuilder) {
        final OkHttpClient client = addInterceptors(okHttpBuilder).connectTimeout(20, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .readTimeout(20, TimeUnit.SECONDS)
                .connectionPool(new ConnectionPool(0, 5, TimeUnit.MINUTES))
                .protocols(List.of(Protocol.HTTP_1_1))
                .build();


        return new Retrofit.Builder()
                .client(client)
                .baseUrl(Boolean.valueOf(ENV.getSandbox()) ? "https://test.salesforce.com": "https://login.salesforce.com")
                .addConverterFactory(SimpleXmlConverterFactory.create(serializer))
                .build()
                .create(serviceClass);
    }

    private static OkHttpClient.Builder addInterceptors(OkHttpClient.Builder builder) {
        return builder
                .addInterceptor(new AllureOkHttp3())
                .addInterceptor(getStatusCode200Interceptor());
    }

    private static Interceptor getStatusCode200Interceptor() throws RuntimeException {
        return chain -> {
            Request request = chain.request();
            okhttp3.Response response = chain.proceed(request);
            if (response.code() < 200 || response.code() > 204) {
                log.severe("********* Request: " + request.toString());
                log.severe("********* Response: " + response.body().string());
                throw new RuntimeException(response.toString());
            }
            return response;
        };
    }

    public static <S> S createServiceXMLParsor(Class<S> serviceClass, OkHttpClient.Builder okHttpBuilder, String baseUrl) {
        final OkHttpClient client = addInterceptors(okHttpBuilder)
                .retryOnConnectionFailure(true)
                .readTimeout(20, TimeUnit.SECONDS)
                .connectionPool(new ConnectionPool(0, 5, TimeUnit.MINUTES))
                .protocols(List.of(Protocol.HTTP_1_1))
                .build();

        return new Retrofit.Builder()
                .client(client)
                .baseUrl(baseUrl)
                .addConverterFactory(SimpleXmlConverterFactory.create(serializer))
                .build()
                .create(serviceClass);
    }
}
