package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class StudyTypeConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "1":
                return "Company Sponsored Interventional Study";
            case "2":
                return "Compassionate Use";
            case "3":
                return "Other studies";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Clinical trials":
                node.setValue("1");
                break;
            case "Compassionate Use":
                node.setValue("2");
                break;
            case "Other studiesr":
                node.setValue("3");
                break;
            default:
                node.setValue("");
        }
    }
}
