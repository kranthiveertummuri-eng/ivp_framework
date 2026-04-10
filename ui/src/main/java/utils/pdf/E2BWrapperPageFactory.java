package utils.pdf;

import java.lang.reflect.Proxy;

class E2BWrapperPageFactory {

    @SuppressWarnings("unchecked")
        static <T> T wrap(T instance, Class<T> itf){
        return (T) Proxy.newProxyInstance(
                itf.getClassLoader(), new Class<?>[]{itf}, new LoggingHandlerE2B(instance)
        );
    }
}