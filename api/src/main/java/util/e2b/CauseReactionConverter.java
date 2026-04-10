package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

public class CauseReactionConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value) {
            case "10016558":
                return "Fever";
            case "10037844":
                return "Rash";
            case "10080342":
                return "Peripheral neuropathy";
            case "10034292":
                return "Penicillin allergy";
            case "10047628":
                return "Vitamin deficiency";
            case "10001723":
                return "Allergic rhinitis";
            default:
                return value;
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        switch (value) {
            case "Fever":
                node.setValue("10016558");
                break;
            case "Rash":
                node.setValue("10037844");
                break;
            default:
                node.setValue("");
        }
    }
}
