package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class SenderTypeConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "1":
                return "Pharmaceutical Company";
            case "2":
                return "Regulatory Authority";
            case "3":
                return "Health professional";
            case "4":
                return "Regional Pharmacovigilance Center";
            case "5":
                return "WHO Collaborating Center for International Drug Monitoring";
            case "6":
                return "Other";
            default:
                return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Pharmaceutical Company":
                node.setValue("1");
                break;
            case "Regulatory Authority":
                node.setValue("2");
                break;
            case "Health professional":
                node.setValue("3");
                break;
            case "Regional Pharmacovigilance Center":
                node.setValue("4");
                break;
            case "WHO Collaborating Center for International Drug Monitoring":
                node.setValue("5");
                break;
            case "Other":
                node.setValue("6");
                break;
            default:
                node.setValue("");
        }
    }
}
