package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class TimeUnitConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "801":
                return "Year";
            case "802":
                return "Month";
            case "803":
                return "Week";
            case "804":
                return "Day";
            case "805":
                return "Hour";
            case "806":
                return "Minute";
            case "807":
                return "Second";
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
            case "Hour":
                node.setValue("805");
                break;
            case "Minute":
                node.setValue("806");
                break;
            case "Second":
                node.setValue("807");
                break;
            default:
                node.setValue("");
        }
    }
}
