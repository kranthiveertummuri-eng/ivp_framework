package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class QualificationConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "1":
                return "Physician";
            case "2":
                return "Pharmacist";
            case "3":
                return "HCP Other";
            case "4":
                return "Lawyer";
            case "5":
                return "Consumer or other non health professional";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Physician":
                node.setValue("1");
                break;
            case "Pharmacist":
                node.setValue("2");
                break;
            case "HCP Other":
                node.setValue("3");
                break;
            case "Lawyer":
                node.setValue("4");
                break;
            case "Consumer or other non health professional":
                node.setValue("5");
                break;
            default:
                node.setValue("");
        }
    }
}
