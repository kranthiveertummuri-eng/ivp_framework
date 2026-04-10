package util.e2b;

import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;


public class YesNoConverter implements Converter<String> {

    @Override
    public String read(InputNode node) throws Exception {
        String value = node.getValue();
        switch (value){
            case "1": return "Yes";
            case "2": return "No";
            case "3": return "Unknown";
            default: return "";
        }
    }

    @Override
    public void write(OutputNode node, String value) throws Exception {
        String stringValue = value.equals("Yes") ? "1" : "2";
        node.setValue(stringValue);
    }
}
