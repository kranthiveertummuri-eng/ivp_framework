package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class ReportTypeConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();

        switch (value) {
            case "1":
                return "Spontaneous";
            case "2":
                return "Clinical Trial";
            case "3":
                return "Other";
            case "4":
                return "Not available to sender (unknown)";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Spontaneous":
                node.setValue("1");
                break;
            case "Clinical Trial":
                node.setValue("2");
                break;
            case "Other":
                node.setValue("3");
                break;
            case "Not available to sender (unknown)":
                node.setValue("4");
                break;
            default:
                node.setValue("");
        }
    }
}
