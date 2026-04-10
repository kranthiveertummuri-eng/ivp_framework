package domain.web.pageobjects.pages;

import java.lang.reflect.Proxy;

public class PageFactory {

    @SuppressWarnings("unchecked")
    public static <T> T wrap(T instance, Class<T> itf) {
        return (T) Proxy.newProxyInstance(
                itf.getClassLoader(), new Class<?>[]{itf}, new LoggingHandler(instance)
        );
    }
}