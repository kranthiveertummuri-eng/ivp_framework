package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class DateFormatConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "102":
                return "yyyy-MM-dd";
            case "204":
                return "yyyy-MM-dd k:mm:ss +00:00";
            default:
                return "yyyy-MM-dd 00:00:00 +00:00";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "yyyy-MM-dd k:mm:ss +00:00":
                node.setValue("204");
                break;
            case "yyyy-MM-dd 00:00:00 +00:00":
                node.setValue("102");
                break;
            default:
                node.setValue("0");
        }
    }
}
