package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;


public class AgeConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "801":
                return "Years";
            case "802":
                return "Months";
            case "803":
                return "Weeks";
            case "804":
                return "Days";
            case "810":
                return "Trimester";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Year":
                node.setValue("801");
                break;
            case "Month":
                node.setValue("802");
                break;
            case "Week":
                node.setValue("803");
                break;
            case "Day":
                node.setValue("804");
                break;
            case "Trimester":
                node.setValue("810");
                break;
            default:
                node.setValue("");
        }
    }
}
