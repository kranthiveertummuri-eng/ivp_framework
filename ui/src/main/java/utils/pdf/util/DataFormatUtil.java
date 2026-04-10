package utils.pdf.util;

import repository.e2b.TableRowData;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataFormatUtil {

    public static Map<String, String> convertListToMap(List<TableRowData> dataList) {
        Map<String, String> formattedData = new HashMap<>();
        for (TableRowData tableRowData : dataList) {
            String elementName = tableRowData.getElementName();
            String elementNumber = tableRowData.getElementNumber();
            String elementData = tableRowData.getElementData();
            formattedData.put(elementName + ":" + elementNumber, elementData);
        }
        return formattedData;
    }
}
