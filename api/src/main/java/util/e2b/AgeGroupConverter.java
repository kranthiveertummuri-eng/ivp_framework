package util.e2b;


import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class AgeGroupConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        switch (node.getValue()) {
            case "1":
                return "Neonate";
            case "2":
                return "Infant";
            case "3":
                return "Child";
            case "4":
                return "Adolescent";
            case "5":
                return "Adult";
            case "6":
                return "Elderly";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Neonate":
                node.setValue("1");
                break;
            case "Infant":
                node.setValue("2");
                break;
            case "Child":
                node.setValue("3");
                break;
            case "Adolescent":
                node.setValue("4");
                break;
            case "Adult":
                node.setValue("5");
                break;
            case "Elderly":
                node.setValue("6");
                break;
            default:
                node.setValue("");
        }
    }
}
