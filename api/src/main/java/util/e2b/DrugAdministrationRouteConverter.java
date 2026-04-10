package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class DrugAdministrationRouteConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "001":
                return "Auricular";
            case "065":
                return "Unknown";
            case "048":
                return "Oral";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Auricular":
                node.setValue("001");
                break;
            case "Unknown":
                node.setValue("065");
                break;
            case "Oral":
                node.setValue("048");
                break;
            default:
                node.setValue("");
        }
    }
}
