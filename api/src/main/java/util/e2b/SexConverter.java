package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class SexConverter implements Converter<String> {
    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "1":
                return "Male";
            case "2":
                return "Female";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Male":
                node.setValue("1");
                break;
            case "Female":
                node.setValue("2");
                break;
            default:
                node.setValue("");
        }
    }
}
