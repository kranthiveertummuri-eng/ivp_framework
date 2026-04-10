package reporting.CustomOperations;

import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.google.common.collect.Multimap;
import lombok.extern.java.Log;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@Log
public class CustomTableExtentReport {

    public String getMarkup(String[][] data, String commaSeparatedHeadersName) {

        String headersArray[] = commaSeparatedHeadersName.split(",");
        StringBuilder sb = new StringBuilder();
        sb.append("<table border=\"1\" width=\"100%\">");
        sb.append("<col style=width:20%> ");
        //sb.append("<col style=width:20%><col style=width:32%><col style=width:33%><col style=width:15%>");
        String ColumnWidth=dynamicColumnWidthExcludingFirstandLastColumn(headersArray.length);

        for (int column = 0; column < headersArray.length-2; column++) {
           // data[0][column] = headersArray[column];
            //Markup markUptext = MarkupHelper.createLabel(data[0][column], ExtentColor.RED);
            sb.append("<col style=width:"+ColumnWidth+">");
        }

        sb.append("<col style=width:14%>");
        sb.append("<thead>");
        sb.append("<tr color=black>");
        for (int column = 0; column < headersArray.length; column++) {
           // data[0][column] = headersArray[column];
            Markup markUptext = MarkupHelper.createLabel(headersArray[column], ExtentColor.WHITE);
            sb.append("<th bgcolor=\"#F0F8FF\">" + markUptext.getMarkup() + "</th>");
        }
        sb.append("</tr>");
        sb.append("</thead>");
        for (int row = 0; row < data.length; row++) {
            sb.append("<tr>");

            for (int col = 0; col < data[row].length; col++) {
                //System.out.println("Column Length" + data[row].length );
                if (col == data[row].length-1) {
                    if(data[row][col].equalsIgnoreCase("pass")){
                        Markup m = MarkupHelper.createLabel(data[row][col], ExtentColor.GREEN);
                        sb.append("<td >" + m.getMarkup() + "</td>");
                    }
                    else if(data[row][col].equalsIgnoreCase("Not Compared")){
                        Markup m = MarkupHelper.createLabel(data[row][col], ExtentColor.CYAN);
                        sb.append("<td >" + m.getMarkup() + "</td>");
                    }
                    else {
                        Markup m1 = MarkupHelper.createLabel(data[row][col], ExtentColor.RED);
                        sb.append("<td>" + m1.getMarkup() + "</td>");
                    }
                }
                else
                    sb.append("<td>" + data[row][col] + "</td>");
            }
            sb.append("</tr>");
        }

        sb.append("</table>");
        return sb.toString();

    }

    public static String dynamicColumnWidthExcludingFirstandLastColumn( int numberofColumns) {
        String widthPercentage=null;
        if(numberofColumns<=2) {
            return "50%";
        }
        numberofColumns=numberofColumns-2;
        int width= (int)(66/numberofColumns);
        widthPercentage=width+"%";
        return  widthPercentage;


    }

    public static String[][] dataForExtentReport(Multimap<String, String> parsedXmlMultiMap, Multimap<String, String> parsedJsonMultiMap, int numberOfColumns, Multimap<String, String> comparisonFlag) {

        String[][] fieldsHtmlTable = new String[parsedXmlMultiMap.keySet().size()+1][numberOfColumns];

        try {
            SoftAssert softAssert = new SoftAssert();

            int rowNumber = 0;
            List<String[]> fieldDifferenceList = new ArrayList<String[]>(20);

            fieldDifferenceList.add(new String[]{"", "", "", ""});


            for (String dataElement : parsedXmlMultiMap.keySet()) {
                rowNumber = rowNumber + 1;
                List<String> xmlValues = (List<String>) parsedXmlMultiMap.get(dataElement);
                List<String> jsonValues = (List<String>) parsedJsonMultiMap.get(dataElement);
                Collections.sort(xmlValues);
                Collections.sort(jsonValues);
                List<String> flagList = (List<String>) comparisonFlag.get(dataElement);
                //Collections.sort(flagList);
                if(flagList.get(0).trim().toLowerCase().equalsIgnoreCase("y")) {
                    if (xmlValues.equals(jsonValues)) {
                        fieldDifferenceList.add(new String[]{dataElement, xmlValues.toString(),
                                jsonValues.toString(), "Pass"});
                    } else {
                        fieldDifferenceList.add(new String[]{dataElement, xmlValues.toString(),
                                jsonValues.toString(), "Fail"});
                        softAssert.fail();
                    }
                }
                else {
                    fieldDifferenceList.add(new String[]{dataElement, xmlValues.toString(),
                            jsonValues.toString(), "Not Compared"});
                }
            }

            //fieldsHtmlTable = new String[fieldDifferenceList.size()][numberOfColumns];

            for (int i = 0; i <fieldDifferenceList.size(); i++) {
                fieldsHtmlTable[i][0] = fieldDifferenceList.get(i)[0];
                fieldsHtmlTable[i][1] = fieldDifferenceList.get(i)[1];
                fieldsHtmlTable[i][2] = fieldDifferenceList.get(i)[2];
                fieldsHtmlTable[i][3] = fieldDifferenceList.get(i)[3];
            }

        } catch (Exception e) {
            log.info( "test-extent-report--------------------------"+e.getMessage());
        }
        return fieldsHtmlTable;
    }
}
