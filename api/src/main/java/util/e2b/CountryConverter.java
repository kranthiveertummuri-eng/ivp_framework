package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

import java.util.Locale;

public class CountryConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String countryCode = node.getValue();
        Locale locale = new Locale("", countryCode);
        return locale.getDisplayCountry();
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        Locale[] locales = Locale.getAvailableLocales();
        for (Locale locale : locales) {
            if (value.equals(locale.getDisplayCountry())) {
               node.setValue(locale.getCountry());
            }
        }
    }
}
