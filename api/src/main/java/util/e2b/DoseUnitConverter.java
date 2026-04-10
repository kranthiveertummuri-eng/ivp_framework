package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class DoseUnitConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "001":
                return "kg";
            case "003":
                return "mg";
            case "004":
                return "ug";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "kg":
                node.setValue("001");
                break;
            case "mg":
                node.setValue("003");
                break;
            default:
                node.setValue("");
        }
    }
}
