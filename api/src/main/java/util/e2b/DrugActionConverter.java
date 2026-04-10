package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class DrugActionConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "1":
                return "Withdrawn";
            case "2":
                return "Reduced";
            case "3":
                return "Increased";
            case "4":
                return "Not Changed";
            case "5":
                return "Unknown";
            case "6":
                return "Not applicable";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Withdrawn":
                node.setValue("1");
                break;
            case "Dose reduced":
                node.setValue("2");
                break;
            case "Dose increased":
                node.setValue("3");
                break;
            case "Dose not changed":
                node.setValue("4");
                break;
            case "Unknown":
                node.setValue("5");
                break;
            case "Not applicable":
                node.setValue("6");
                break;
            default:
                node.setValue("");
        }
    }
}
