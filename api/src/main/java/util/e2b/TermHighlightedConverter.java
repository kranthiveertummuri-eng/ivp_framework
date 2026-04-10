package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class TermHighlightedConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "1":
            case "3":
                return "Yes";
            case "2":
            case "4":
                return "No";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Yes, highlighted by the reporter, NOT serious":
                node.setValue("1");
                break;
            case "No, not highlighted by the reporter, NOT serious":
                node.setValue("2");
                break;
            case "Yes, highlighted by the reporter, SERIOUS":
                node.setValue("3");
                break;
            case "No, not highlighted by the reporter, SERIOUS":
                node.setValue("4");
                break;
            default:
                node.setValue("");
        }
    }
}
