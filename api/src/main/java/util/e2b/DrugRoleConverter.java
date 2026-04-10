package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class DrugRoleConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "1":
                return "Suspect";
            case "2":
                return "Concomitant";
            case "3":
                return "Interacting";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Suspect":
                node.setValue("1");
                break;
            case "Concomitant":
                node.setValue("2");
                break;
            case "Interacting":
                node.setValue("3");
                break;
            default:
                node.setValue("");
        }
    }
}
