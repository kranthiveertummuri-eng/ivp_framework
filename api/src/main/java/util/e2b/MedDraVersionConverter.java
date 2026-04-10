package util.e2b;

import helpers.EnvironmentHelper;
import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class MedDraVersionConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (EnvironmentHelper.ENV.getIvpPteCode()) {
            case "DITA0007":
                return "25.1";
            case "SITG0002":
            case "SITG0004":
                return "26.0";
            default:
                return value;
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        node.setValue(value);
    }
}
