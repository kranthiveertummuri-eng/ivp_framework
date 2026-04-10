package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class IndicationOfUseConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "10061758":
                return "Chemotherapy";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Chemotherapy":
                node.setValue("10061758");
                break;
            default:
                node.setValue("");
        }
    }
}
