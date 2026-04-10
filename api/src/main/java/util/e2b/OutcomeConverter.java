package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class OutcomeConverter implements Converter<String> {


    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "1":
                return "recovered/resolved";
            case "2":
                return "recovering/resolving";
            case "3":
                return "not recovered/not resolved";
            case "4":
                return "recovered/resolved with sequelae";
            case "5":
                return "Fatal";
            case "6":
                return "Unknown";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "recovered/resolved":
                node.setValue("1");
                break;
            case "recovering/resolving":
                node.setValue("2");
                break;
            case "not recovered/not resolved":
                node.setValue("3");
                break;
            case "recovered/resolved with sequelae":
                node.setValue("4");
                break;
            case "Fatal":
                node.setValue("5");
                break;
            case "Unknown":
                node.setValue("6");
                break;
            default:
                node.setValue("");
        }
    }
}
