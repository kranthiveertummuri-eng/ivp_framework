package utils.reportingUtils;

import lombok.Getter;
import lombok.extern.java.Log;
import org.testng.asserts.SoftAssert;
import repository.e2b.TableRowData;
import utils.pdf.util.DataFormatUtil;

import java.util.List;
import java.util.Map;

@Log
@Getter
public class ReportingOperation {

    SoftAssert softAssert;

    public ReportingOperation(SoftAssert softAssert) {
        this.softAssert = softAssert;
    }

    public String[][] dataForExtentReportTable(List<TableRowData> xmlData, List<TableRowData> pdfData) {
        Map<String, String> pdfFormattedData;
        Map<String, String> xmlFormattedData;
        pdfFormattedData = DataFormatUtil.convertListToMap(pdfData);
        xmlFormattedData = DataFormatUtil.convertListToMap(xmlData);
        int i = 0;
        String[][] fieldsHtmlTable = new String[xmlFormattedData.keySet().size()][4];

        for (String section : xmlFormattedData.keySet()) {
            fieldsHtmlTable[i][0] = section;

            if (pdfFormattedData.containsKey(section)) {
                fieldsHtmlTable[i][1] = xmlFormattedData.get(section);
                fieldsHtmlTable[i][2] = pdfFormattedData.get(section);
                fieldsHtmlTable[i][3] = xmlFormattedData.get(section).equals(pdfFormattedData.get(section)) ? "pass": "fail";
            } else {
                fieldsHtmlTable[i][1] = xmlFormattedData.get(section);
                fieldsHtmlTable[i][2] = "No Value Present in PDF File";
                fieldsHtmlTable[i][3] = "fail";
            }
            softAssert.assertTrue(xmlFormattedData.get(section).equals(pdfFormattedData.get(section)), "Report section '" + section + "' does not have a row " + xmlFormattedData.get(section));
            i++;
        }
        return fieldsHtmlTable;
    }

}
