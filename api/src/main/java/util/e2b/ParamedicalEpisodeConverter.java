package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class ParamedicalEpisodeConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "10038280":
                return "Regional enteritis";
            case "10001723":
                return "Allergic rhinitis";
            default:
                return value;
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Regional Enteritis":
                node.setValue("10038280");
                break;
            default:
                node.setValue("");
        }
    }
}
