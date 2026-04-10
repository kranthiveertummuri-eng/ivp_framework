package utils.pdf.parsing.e2b;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;
import org.apache.pdfbox.pdmodel.PDDocument;
import repository.e2b.TableRowData;
import utils.pdf.reader.PdfParser;
import utils.pdf.reader.PdfTableStripper;
import utils.pdf.reader.pdfRegions;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.List;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.apache.commons.lang3.StringUtils.normalizeSpace;
import static utils.pdf.util.pdfStringUtil.*;

@Log
public class E2bregions extends pdfRegions {
    public PDDocument pdDocument;
    @Setter
    @Getter

    List<String> headings = new ArrayList<>();

    public E2bregions(File file) {
        super(file);
        parser.setStartPage(0);
    }

    public int pageno;
    List<Integer> y_Coordinates;
    List<Integer> x_Coordinates;
    public static String mergeReportColumnsName = "Existing Case (C), Intake Record (I), Selected (C/I)";

    private List<String> pdfText = parser.getAllTextStartingFromPage(0);

    public List<String> getallValueFromPdf() {
        List<String> pdfAllReporterName = pdfText;
        return pdfAllReporterName;
    }

    public static String replaceLineBreakWithSpace(String string) {
        return string.replace("\r\n", "").replace("\n", "");
    }

    public static String multiLineBreakWithSpace(String string) {
        return string.replace("\r\n", " ").replace("\n", " ");
    }

    public static String removeStringafterLineBreak(String string) {
        return string.substring(0, string.indexOf("\r\n"));
    }

    public List<String> getKeyValueFromPdf(String boxTitle) {
        //testSteps.log(Status.INFO, "Getting key and value from PDF");
        List<String> pdfAllReporterName = parseKeyValue(boxTitle);
        return pdfAllReporterName;
    }

    public Multimap<String, String> pdfReportParsingR3(Multimap<String, String> pdfDataPath) {

        Multimap<String, String> r3ParseDataFrompdf = ArrayListMultimap.create();
        for (String dataElement : pdfDataPath.keySet()) {
            List<String> pdfPaths = (List<String>) pdfDataPath.get(dataElement);
            for (int i = 0; i < pdfPaths.size(); i++) {
                List<String> pdfText = getKeyValueFromPdf(pdfPaths.get(i));
                for (int j = 0; j < pdfText.size(); j++) {
                    log.info("Data Element -->" + dataElement + "   PDF Value --->   " + pdfText.get(j));
                    r3ParseDataFrompdf.put(dataElement, pdfText.get(j));
                }

            }

        }
        return r3ParseDataFrompdf;
    }

    public Multimap<String, String> pdfReportParsingR2(Multimap<String, String> pdfDataPath) {

        Multimap<String, String> r2ParseDataFrompdf = ArrayListMultimap.create();
        for (String dataElement : pdfDataPath.keySet()) {
            List<String> pdfPaths = (List<String>) pdfDataPath.get(dataElement);
            for (int i = 0; i < pdfPaths.size(); i++) {
                List<String> pdfText = getR2KeyValueFromPdf(pdfPaths.get(i));
                for (int j = 0; j < pdfText.size(); j++) {
                    // log.info("Data Element -->" + dataElement + "   PDF Value --->   " + pdfText.get(j));
                    r2ParseDataFrompdf.put(dataElement, pdfText.get(j));
                }

            }

        }
        return r2ParseDataFrompdf;
    }


    public Multimap<String, String> getDiffReportIntakeValueFromPdf(Multimap<String, String> pdfDataPath) {
        Multimap<String, String> caseCompareParseData = ArrayListMultimap.create();
        for (String dataElement : pdfDataPath.keySet()) {
            List<String> pdfPaths = (List<String>) pdfDataPath.get(dataElement);
            for (int i = 0; i < pdfPaths.size(); i++) {
                List<String> pdfAllReporterName = parseDiffReportIntakeKeyValue(pdfPaths.get(i));
                for (int j = 0; j < pdfAllReporterName.size(); j++) {
                    log.info("Data Element -->" + pdfPaths.get(i) + "   PDF Value --->   " + pdfAllReporterName.get(j).toString());
                    caseCompareParseData.put(dataElement, pdfAllReporterName.get(j));
                }
            }
            //testSteps.log(Status.INFO, "Getting key and value from PDF");


        }
        return caseCompareParseData;
    }

    private List parseDiffReportIntakeKeyValue(String boxTitle) {
        List<String> names = null;
        try {
            parser.getStringCoordinates(boxTitle.trim());
            y_Coordinates = parser.y_Coordinates;
            List<Integer> page_Numbers = parser.page_Numbers;
            names = new ArrayList<String>();
            for (int i = 0; i < y_Coordinates.size(); i++) {
                pageno = page_Numbers.get(i);
                String box = getDiffReportIntakeCellValue(i, boxTitle);
                byte[] ascii = box.getBytes(StandardCharsets.US_ASCII);
                String asciiString = new String(ascii, "UTF8");
                String boxconv = asciiString.replace("?", " ").trim();
                names.add(boxconv);
            }
            return names;
        } catch (Exception e) {

        }
        return names;
    }

    public String getDiffReportIntakeCellValue(int i, String boxTitle) {
        String data;
        try {
            data = replaceLineBreakWithSpace((getDiffReportIntakeNextTitle(i, boxTitle).getText(0, 0)));
        } catch (NullPointerException e) {
            data = "";
        }
        return data;
    }

    public Multimap<String, List<String>> getMergeReportParsedValue(Multimap<String, String> pdfDataPath) {
        Multimap<String, List<String>> caseCompareParseData = ArrayListMultimap.create();
        for (String columnName : pdfDataPath.keySet()) {
            List<String> pdfPaths = (List<String>) pdfDataPath.get(columnName);

            for (int i = 0; i < pdfPaths.size(); i++) {
                String boxTitle = pdfPaths.get(i);
                List<List<String>> pdfAllReporterName = parseMergeReportRowDataAllColumns(boxTitle);
                for (int j = 0; j < pdfAllReporterName.size(); j++) {
                    // log.info("Data Element -->" + pdfPaths.get(i) + "   PDF Value --->   " + pdfAllReporterName.get(j).toString());
                    caseCompareParseData.put(pdfPaths.get(i), pdfAllReporterName.get(j));
                }
            }
            //testSteps.log(Status.INFO, "Getting key and value from PDF");


        }
        return caseCompareParseData;

    }


    private List parseMergeReportRowDataAllColumns(String boxTitle) {
        String[] columnNames = mergeReportColumnsName.split(",");
        List<List<String>> mutliRowData = new ArrayList<>();
        try {
            parser.getStringCoordinates(boxTitle.trim());
            y_Coordinates = parser.y_Coordinates;
            List<Integer> page_Numbers = parser.page_Numbers;

            for (int i = 0; i < y_Coordinates.size(); i++) {
                List<String> names = new ArrayList<String>();
                pageno = page_Numbers.get(i);
                for (int colno = 0; colno < columnNames.length; colno++) {
                    String box = getMergeReportCellValue(i, boxTitle, columnNames[colno]);
                    byte[] ascii = box.getBytes(StandardCharsets.US_ASCII);
                    String asciiString = new String(ascii, "UTF8");
                    String boxconv = asciiString.replace("?", " ").trim();
                    names.add(boxconv);
                }
                mutliRowData.add(i, names);

            }
            return mutliRowData;
        } catch (Exception e) {

        }
        return mutliRowData;
    }

    public String getMergeReportCellValue(int i, String boxTitle, String columnName) {
        String data;
        try {
            data = replaceLineBreakWithSpace((getMergeReportNextTitle(i, boxTitle, columnName).getText(0, 0)));
        } catch (NullPointerException e) {
            data = "";
        }
        return data;
    }

    public PdfTableStripper getDiffReportIntakeNextTitle(int i, String boxTitle) {
        region = buildDiffReportIntakeRegion(boxTitle, parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }

    public PdfTableStripper getMergeReportNextTitle(int i, String boxTitle, String columnName) {
        region = buildMergeReportRegion(boxTitle, columnName, parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }

    public PdfTableStripper getSummaryFollowUpReportNextTitle(int i, String boxTitle) {
        region = buildDiffReportIntakeRegion(boxTitle, parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }


    public List getAllLabelData(String pdfPath) throws IOException {
        List<String> pdfAllReporterName = getleftint(pdfPath);

        return pdfAllReporterName;
    }

    public List<String> getleftint(String pdfPath) {
        List<String> names = new ArrayList<String>();
        int page = 0;
        int er = parser.endPageNumber;
        for (page = 0; page < er; page++) {
            int colSize = gettextleft(page, pdfPath).getColumns();
            int rowSize = gettextleft(page, pdfPath).getRows();
            for (int column = 0; column < colSize; ++column) {
                for (int row = 0; row < rowSize; ++row) {
                    String box = removeStringafterLineBreak((gettextleft(page, pdfPath).getText(row, column)));
                    //add ascii

                    byte[] ascii = box.getBytes(StandardCharsets.US_ASCII);
                    String asciiString = null;
                    try {
                        asciiString = new String(ascii, "UTF8");
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                    String boxconv = asciiString.replace("?", " ");
                    names.add(boxconv);
                }
            }
        }
        if (pdfPath.equalsIgnoreCase("datatags")) {
            Predicate<String> emailFilter = Pattern
                    .compile("^[A-Za-z ]+$")
                    .asPredicate();
            names = names
                    .stream()
                    .filter(emailFilter.negate()).filter(x -> !x.isEmpty() && !x.equals("(") && !x.equals(")"))
                    .collect(Collectors.toList());

        } else {
            names = names.stream()
                    .filter(x -> !x.isEmpty() && !x.equals("Data") && x.length() < 40)    // or Objects::nonNull
                    .collect(Collectors.toList());
        }
        names = names.stream().distinct().collect(Collectors.toList());

        List<String> xc0rdinated = new ArrayList<String>();
        for (int i = 0; i < names.size(); i++) {
            parser.getStringXCoordinates(names.get(i));
            y_Coordinates = parser.y_Coordinates;
            if (y_Coordinates.isEmpty()) {
                continue;
            }

            int count = (int) y_Coordinates.toString().chars().filter(ch -> ch == ',').count();
            if (count == 0) {
                String finalName = names.get(i) + y_Coordinates;
                xc0rdinated.add(finalName);
            } else {
                String[] data = y_Coordinates.toString().split(",");
                for (int size = 0; size < count; size++) {

                    if (size == 0) {
                        String finalName = names.get(i) + data[size] + "]";
                        xc0rdinated.add(finalName);

                    } else {
                        String finalName = names.get(i) + "[" + data[size].trim() + "]";
                        xc0rdinated.add(finalName);
                    }

                }
            }


        }
        return xc0rdinated;
    }

    public PdfTableStripper gettextleft(int page, String pdfPath) {

        if (pdfPath.equalsIgnoreCase("label")) {
            region = buildE2bRegionBetweenRowsleftlabel();
        } else if (pdfPath.equalsIgnoreCase("datalabel")) {

            region = buildE2bRegionBetweenRowsleft();
        } else if (pdfPath.equalsIgnoreCase("datatags")) {

            region = buildE2bRegionBetweenRowslefttags();
        }

        return pdfDocumentLoader.setupDocument(region, 1, page);
    }

    public List getHeaderData(String boxTitle) {
        if (boxTitle.equalsIgnoreCase("Element Logo")) {
            List<String> pdfAllPagesHeader = parseHeaderValue(boxTitle);
            //List<String> pdfPageHeader = pdfAllPagesHeader.stream().distinct().collect(Collectors.toList());
            return pdfAllPagesHeader;
        } else {
            List<String> pdfAllPagesHeader = parseHeaderValue(boxTitle);
            List<String> pdfPageHeader = pdfAllPagesHeader.stream().distinct().collect(Collectors.toList());
            return pdfPageHeader;
        }
    }

    private List parseHeaderValue(String boxTitle) {
        int headerCoordinates = parser.getHeaderStringCoordinates(boxTitle);
        // int pageno = parser.endPageNumber;


        // testSteps.log(Status.INFO, "Getting key and value from PDF");
        int er = parser.endPageNumber;
        List<String> pdfHeaderValue = new ArrayList<String>();
        for (int i = 0; i < er; i++) {
            if (boxTitle.equalsIgnoreCase("Element Logo")) {
                String pdfHeader = parseHeaderLogo(i).getColumnText(0).get(0).trim();
                pdfHeaderValue.add(pdfHeader);
            } else {
                String pdfHeader = replaceLineBreakWithSpace(getNextHeaderTitle(headerCoordinates, boxTitle).getColumnText(0).get(0)).trim();
//add ascii
                byte[] ascii = pdfHeader.getBytes(StandardCharsets.US_ASCII);
                String asciiString = null;
                try {
                    asciiString = new String(ascii, "UTF8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                String pdfHeaderconv = asciiString.replace("?", " ");
                pdfHeaderValue.add(pdfHeaderconv);
            }
        }


        return pdfHeaderValue;
    }

    public PdfTableStripper getNextHeaderTitle(int headerCoordinates, String boxTitle) {
        region = buildE2bRegionBetweenRowsHeader(boxTitle, parser, headerCoordinates);
        return pdfDocumentLoader.setupDocument(region, 1, 1);
    }

    public List getFooterDate() throws IOException {
        int er = parser.endPageNumber;
        List<String> pdfAllFooterDates = new ArrayList<>();
        for (int i = 0; i < er; i++) {
            String pdfAllReporterName = replaceLineBreakWithSpace(parseFooterDateTime(i).getColumnText(0).get(0)).trim();

            pdfAllFooterDates.add(pdfAllReporterName);
        }
        return pdfAllFooterDates;
    }


    public PdfTableStripper parseFooterDateTime(int pageNo) {


        region = dateTimeFooter();
        return pdfDocumentLoader.setupDocument(region, 1, pageNo);

    }

    public PdfTableStripper parseHeaderLogo(int pageNo) {


        region = elementLogoHeader();
        return pdfDocumentLoader.setupDocument(region, 1, pageNo);

    }

    private List parseKeyValue(String boxTitle) {
        parser.getStringCoordinates(boxTitle);
        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();
        for (int i = 0; i < y_Coordinates.size(); i++) {
            pageno = page_Numbers.get(i);
            String box = getCellValue(i, boxTitle);
            byte[] ascii = box.getBytes(StandardCharsets.US_ASCII);
            String asciiString = null;
            try {
                asciiString = new String(ascii, "UTF8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            String boxconv = asciiString.replace("?", " ");
            names.add(boxconv.trim());
        }
        return names;
    }

    public String getCellValue(int i, String boxTitle) {
        try {
            return replaceLineBreakWithSpace((getNextTitle(i, boxTitle).getText(0, 0)));
        } catch (NullPointerException e) {
            log.info("No PDF value found " + e.getMessage());
            return "[No Value]";
        }
    }

    public PdfTableStripper getNextTitle(int i, String boxTitle) {
        region = buildE2bRegionBetweenRows(boxTitle, parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }

    public List getR2KeyValueFromPdf(String boxTitle) {
        // testSteps.log(Status.INFO, "Getting key and value from PDF");
        List<String> pdfAllReporterName = parseR2KeyValue(boxTitle);
        return pdfAllReporterName;
    }

    public List<TableRowData> getR2RowData(List<TableRowData> tableRowData) {
        List<TableRowData> pdfData = new ArrayList<>();
        for (TableRowData sectionData : tableRowData) {
            System.out.println("************** " + sectionData.getElementName() + " - " + sectionData.getElementNumber() + " - " + sectionData.getElementData() + " ************");
            String elementName = sectionData.getElementName();
            if (elementName.contains("\n")) {
                elementName = elementName.split("\n")[0].trim();
            }
            try {
                pdfData.addAll(parseR2Row(elementName));
            } catch (NullPointerException e) {
                e.getMessage();
            }
        }
        return pdfData;

    }

    public List getR2PlusKeyValueFromPdf(String boxTitle) throws IOException {
        // testSteps.log(Status.INFO, "Getting key and value from PDF");
        List<String> pdfAllReporterName = parseR2PlusKeyValue(boxTitle);
        return pdfAllReporterName;
    }


    private List parseR2PlusKeyValue(String boxTitle) throws IOException {
        Multimap<String, ArrayList<Integer>> multiMapForTextAttributes = parser.getStringCoordinates(boxTitle);

        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();
        for (int i = 0; i < y_Coordinates.size(); i++) {
            List<ArrayList<Integer>> objectList = (List<ArrayList<Integer>>) multiMapForTextAttributes.get(boxTitle);
            int font = objectList.get(2).get(i);
            pageno = page_Numbers.get(i);
            String box = getR2CellValue(i, boxTitle, font);
            names.add(box.trim());
        }
        return names;
    }

    private List<TableRowData> parseR2Row(String boxTitle) {
        Multimap<String, ArrayList<Integer>> multiMapForTextAttributes = parser.getStringCoordinates(boxTitle);
        List<TableRowData> rowsData = new ArrayList<>();

        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();

        for (int i = 0; i < y_Coordinates.size(); i++) {
            List<ArrayList<Integer>> objectList = (List<ArrayList<Integer>>) multiMapForTextAttributes.get(boxTitle);
            int Font = objectList.get(2).get(i);
            //System.out.println("Font Size Number -->"+ Font);
            pageno = page_Numbers.get(i);
            rowsData.add(getR2RowDataAllColumns(i, boxTitle, Font));
        }
        return rowsData;
    }


    private List parseR2KeyValue(String boxTitle) {
        Multimap<String, ArrayList<Integer>> multiMapForTextAttributes = parser.getStringCoordinates(boxTitle);


        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();

        for (int i = 0; i < y_Coordinates.size(); i++) {
            List<ArrayList<Integer>> objectList = (List<ArrayList<Integer>>) multiMapForTextAttributes.get(boxTitle);
            int Font = objectList.get(2).get(i);
            //System.out.println("Font Size Number -->"+ Font);
            pageno = page_Numbers.get(i);
            String box = getR2CellValue(i, boxTitle, Font);
            names.add(box.trim());
        }
        return names;
    }

    public String getR2CellValue(int i, String boxTitle, int fontSize) {
        return multiLineBreakWithSpace((getR2NextTitle(i, boxTitle, fontSize).getText(0, 0)));
    }

    public TableRowData getR2RowDataAllColumns(int i, String boxTitle, int fontSize) {
        TableRowData rowData = new TableRowData();
        String columnValue = null;
        if (boxTitle.equalsIgnoreCase("MedDRA Version for Autopsy Determined")) {
            System.out.println(boxTitle);
        }


        region = buildR2E2bRegionForOneCompleteRow(50, parser, y_Coordinates.get(i), pageno, fontSize, 210);
        //int height= (int) region.getHeight();
        //parser.getSubSectionImage(25,y_Coordinates.get(i), 230, height, pageno );
        columnValue = multiLineBreakWithSpace((pdfDocumentLoader.setupDocument(region, 1, pageno - 1).getText(0, 0)));
        System.out.println("First Row Data-->" + columnValue);
        rowData.setElementName(columnValue.trim());


        region = buildR2E2bRegionForOneCompleteRow(265, parser, y_Coordinates.get(i), pageno, fontSize, 80);
        //height= (int) region.getHeight();
        // parser.getSubSectionImage(269,y_Coordinates.get(i)+1, 100, height, pageno );
        columnValue = multiLineBreakWithSpace((pdfDocumentLoader.setupDocument(region, 1, pageno - 1).getText(0, 0)));
        System.out.println("Second Row Data-->" + columnValue);
        rowData.setElementNumber(columnValue.trim());


        region = buildR2E2bRegionForOneCompleteRow(320, parser, y_Coordinates.get(i), pageno, fontSize, 220);
        // height= (int) region.getHeight();
        // parser.getSubSectionImage(320,y_Coordinates.get(i), 220, height, pageno );
        columnValue = multiLineBreakWithSpace((pdfDocumentLoader.setupDocument(region, 1, pageno - 1).getText(0, 0)));
        System.out.println("Third Row Data-->" + columnValue);
        rowData.setElementData(columnValue.trim());

        return rowData;
    }

    public PdfTableStripper getR2NextTitle(int i, String boxTitle, int fontSize) {


        region = buildR2E2bRegionBetweenRows(boxTitle, parser, y_Coordinates.get(i), pageno, fontSize);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }


    public List getDiffReportCaseValueFromPdf(String boxTitle) throws IOException {
        //testSteps.log(Status.INFO, "Getting key and value from PDF");
        List<String> pdfAllReporterName = parseDiffReportCaseKeyValue(boxTitle);
        return pdfAllReporterName;
    }

    private List parseDiffReportCaseKeyValue(String boxTitle) throws IOException {
        parser.getStringCoordinates(boxTitle.trim());
        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();
        for (int i = 0; i < y_Coordinates.size(); i++) {
            pageno = page_Numbers.get(i);
            String box = getDiffReportCaseCellValue(i, boxTitle);
            byte[] ascii = box.getBytes(StandardCharsets.US_ASCII);
            String asciiString = new String(ascii, "UTF8");
            String boxconv = asciiString.replace("?", " ").trim();
            names.add(boxconv);
        }
        return names;
    }

    public String getDiffReportCaseCellValue(int i, String boxTitle) {
        String data;
        try {
            data = replaceLineBreakWithSpace((getDiffReportCaseNextTitle(i, boxTitle).getText(0, 0)));
        } catch (NullPointerException e) {
            data = "";
        }
        return data;
    }

    public PdfTableStripper getDiffReportCaseNextTitle(int i, String boxTitle) {
        region = buildDiffReportCaseeRegion(boxTitle, parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }

    public List footerPageNumberFormat() throws IOException {
        int er = parser.endPageNumber;
        List<String> expectedFooterPageNumber = new ArrayList<>();
        for (int i = 1; i <= er; i++) {
            String pdfAllReporterName = "Page " + i + " of " + er;
//ascii change code

            expectedFooterPageNumber.add(pdfAllReporterName);
        }
        return expectedFooterPageNumber;
    }

    public List getFooterPageNumberFormat() throws IOException {
        int er = parser.endPageNumber;
        List<String> pdfAllFooterDates = new ArrayList<>();
        for (int i = 0; i < er; i++) {
            String pdfAllReporterName = replaceLineBreakWithSpace(parseFooterPageNumber(i).getColumnText(0).get(0)).trim();
//pdf ascii change
            byte[] ascii = pdfAllReporterName.getBytes(StandardCharsets.US_ASCII);
            String asciiString = new String(ascii, "UTF8");
            String pdfAllReporterNameconv = asciiString.replace("?", " ");
            pdfAllFooterDates.add(pdfAllReporterNameconv);
        }
        return pdfAllFooterDates;
    }

    public PdfTableStripper parseFooterPageNumber(int pageNo) {


        region = pageNumberFooter();
        return pdfDocumentLoader.setupDocument(region, 1, pageNo);

    }

    public List getSubsectionHeadings(String boxTitle) {
        List<String> pdfAllReporterName = parseSubHeading(boxTitle);
        return pdfAllReporterName;
    }

    public List getMainHeadingFromPdf() {
        String listString = "";
        for (String s : pdfText) {
            listString += s + "\t";
        }
        List<String> pdfTexttoList = Arrays.asList(listString.split("\r\n"));
        List<String> pdfAllHeadingsfont = pdfTexttoList.stream().filter(str -> str.contains("Arial-BoldMT]") && str.contains("(") && !str.contains("Report Type")).collect(Collectors.toList());
        List<String> pdfAllHeadings = pdfAllHeadingsfont.stream().map(x -> x.substring(x.indexOf("]") + 1)).collect(Collectors.toList());
        List<String> names = new ArrayList<String>();

        for (int i = 0; i < pdfAllHeadings.size(); i++) {
            String box = pdfAllHeadings.get(i).trim();
            String font = replaceLineBreakWithSpace(parser.getTextFont(box)).trim();
            names.add(font);
        }
        return names;
    }

    private List parseSubHeading(String boxTitle) {
        parser.getBoldStringCoordinates(boxTitle);
        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();

        for (int i = 0; i < y_Coordinates.size(); i++) {
            pageno = page_Numbers.get(i);
            if (y_Coordinates.get(i) <= 97 || y_Coordinates.get(i) <= 102) {
                String boxPreviuos = getPreviuosPageSubHeadingfromPdf(i).trim();

                String fontPreiuos = replaceLineBreakWithSpace(parser.getTextFont(boxPreviuos)).trim();
                names.add(fontPreiuos);
            } else {
                String box = getSubHeadingfromPdf(i).trim();
                String font = replaceLineBreakWithSpace(parser.getTextFont(box)).trim();
                names.add(font);
            }
        }
        return names;
    }

    public String getSubHeadingfromPdf(int i) {
        return replaceLineBreakWithSpace(removeStringafterLineBreak((getSubHeadingfromRegion(i).getText(0, 0))));
    }

    public String getPreviuosPageSubHeadingfromPdf(int i) {
        return replaceLineBreakWithSpace(removeStringafterLineBreak((getPreviuosPageSubHeadingfromRegion(i).getText(0, 0))));
    }

    public PdfTableStripper getSubHeadingfromRegion(int i) {
        region = buildE2bRegionforSubSectionHeading(parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }

    public PdfTableStripper getPreviuosPageSubHeadingfromRegion(int i) {
        region = buildE2bRegionforPreviuosSubSectionHeading(parser, y_Coordinates.get(i), pageno - 1);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 2);
    }

    public PdfTableStripper getTagsFromPdf(int pageno) {
        region = buildE2bRegionByTag();
        return pdfDocumentLoader.setupDocument(region, 1, pageno);
    }

    public String[] filterAllPdgTags(List<String> tags) {
        List<String> tagList = new ArrayList<>();
        String[] lineBreakList = removeInfoInSquareBrackets(tags.toString()).split(" ");
        for (String element : lineBreakList) {
            if (element.matches("[A-Z][.].*") || element.contains("Number")) {
                tagList.add(element.contains(",") ? element.substring(0, element.length() - 1).trim() : element.trim());
            }
        }
        tagList.remove("Number");
        String[] allSectionWiseElem = splitListToStringArrayBySymbol(tagList, ", Number,");
        return allSectionWiseElem;
    }

    // Tag Sorting order Logic
    public String[] getSortedTags() throws IOException {
        int endPageCount = parser.endPageNumber;
        List<String> allPdfTags = new ArrayList<>();
        IntStream.range(0, endPageCount).forEach(
                page ->
                        IntStream.range(0, getTagsFromPdf(page).getRows())
                                .forEach(getTag -> allPdfTags.add(normalizeSpace(getTagsFromPdf(page).getText(getTag, 0))))
        );
        String[] allSectionTags = filterAllPdgTags(allPdfTags);
        return allSectionTags;
    }

    public List<String> getAllSubheadings() {
        List<String> headings = parser.findAllSubHeadings();
        return headings;
    }

    public List<String> getHeadersOccurence(String pdfPath, int actualJsonOccurrence) {
        if (getHeadings().isEmpty()) {
            setHeadings(parser.findAllSubHeadings());
        }
        List<String> actualSubHeaders = new ArrayList<>();
        if (actualJsonOccurrence != 0)
            IntStream.range(1, actualJsonOccurrence + 1).forEach(
                    occurence -> {
                        actualSubHeaders.add(occurence + getSubsScript(occurence) + " " + pdfPath);
                    }
            );
        return actualSubHeaders;
    }

    public List<String> getDiffReportHeadersOccurence(String pdfPath, int actualJsonOccurrence) {
        if (getHeadings().isEmpty()) {
            setHeadings(parser.findAllDiffReportSubHeadings());
        }
        List<String> actualSubHeaders = new ArrayList<>();
        if (actualJsonOccurrence != 0)
            IntStream.range(1, actualJsonOccurrence + 1).forEach(
                    occurence -> {
                        actualSubHeaders.add(occurence + getSubsScript(occurence) + " " + pdfPath);
                    }
            );
        return actualSubHeaders;
    }

    // Multi Line logic starts from here
    public List getMltiLineKeyValueFromPdf(String boxTitle, List<Object> jsonList) throws IOException {
        List<String> pdfAllReporterName = parseMultiLineKeyValue(boxTitle, jsonList);
        return pdfAllReporterName;
    }

    public List getMultiLineKeyValueFromPdf(String boxTitle, List<Object> jsonList) throws IOException {
        List<String> pdfAllReporterName = parseMultiLineKeyValue(boxTitle, jsonList);
        return pdfAllReporterName;
    }

    private List parseMultiLineKeyValue(String boxTitle, List<Object> jsonList) throws IOException {
        parser.getStringCoordinates(boxTitle);
        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<>();
        for (int i = 0; i < y_Coordinates.size(); i++) {
            pageno = page_Numbers.get(i);
            String box = getMultiLineCellValue(i, jsonList.get(i));
            names.add(box.trim());
        }
        return names;
    }

    public String getMultiLineCellValue(int i, Object jsonData) {
        return multiLineBreakWithSpace((getNextTitleForMultiLineData(i, jsonData).getText(0, 0)));
    }

    //new method
    public PdfTableStripper getNextTitleForMultiLineData(int i, Object jsonData) {
        Object boxTitle = jsonData;
        region = widthForMultiLineString(boxTitle, parser, y_Coordinates.get(i), pageno);
        return pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
    }

    public String[] getE2BSortedTagsFormat() {
        parser.getE2bSortedDataLabels();
        String[] data = PdfParser.sortedDataLabels.toString().replaceAll("\\[ElementNumber,|\\]", "").split(", ElementNumber,");
        return data;
    }

    public String getDiffReportSortedlabels() throws IOException {
        parser.getDifferenceReportSortedDataLabels();
        String data = PdfParser.sortedDataLabels.toString().replaceAll("\\[|\\]", "");
        return data;
    }

    public List getHeader() {
        List<String> pdfAllPagesHeader = parseHeaderValue();
        return pdfAllPagesHeader;
    }

    private List parseHeaderValue() {
        int er = parser.endPageNumber;
        pageno = er;
        List<String> pdfHeaderValue = new ArrayList<String>();
        for (int i = 0; i < er; i++) {
            if (parseHeaderRegion(i).getRows() == 0 && parseHeaderRegion(i).getColumns() == 0) {
                continue;
            }
            String pdfHeader = parseHeaderRegion(i).getColumnText(0).get(0).trim();
            pdfHeaderValue.add(pdfHeader);
        }
        return pdfHeaderValue;
    }

    public PdfTableStripper parseHeaderRegion(int pageNo) {
        region = elementDraftHeader();
        return pdfDocumentLoader.setupDocument(region, 1, pageNo);
    }

    public List getSectionEndValueFromPdf(String boxTitle) throws IOException {
        // testSteps.log(Status.INFO, "Getting key and value from PDF");
        List<String> pdfAllReporterName = parseSectionEndKeyValue(boxTitle);
        return pdfAllReporterName;
    }

    private List parseSectionEndKeyValue(String boxTitle) {
        parser.getStringCoordinates(boxTitle);
        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        List<String> names = new ArrayList<String>();
        for (int i = 0; i < y_Coordinates.size(); i++) {
            pageno = page_Numbers.get(i);
            String box = parser.getSectionEndMultiLineData(pageno, y_Coordinates.get(i));
            names.add(box.trim());
        }
        return names;
    }

    public List<String> getAllheadings() {
        List<String> headings = parser.findHeadings();
        return headings;
    }

    public Map<String, String> getAllE2BDataLablesWithTags() {
        return parser.getAllE2BDataLables(0);
    }

    public void closeDocument() {
        pdfDocumentLoader.closeDocument();
    }

    public String[] getVerfificationReportSortedTagsFormat() {
        parser.getVerificationSortedDataLabels();
        String[] data = PdfParser.sortedDataLabels.toString().replaceAll("\\[ElementNumber,|\\]", "").split(", ElementNumber,");
        return data;
    }


    public List<ArrayList<String>> getColorKeyValueFromPdf(String boxTitle) throws IOException {
        // testSteps.log(Status.INFO, "Extracting color from PDF");
        List<ArrayList<String>> colorRgbValues = parseColorKeyValue(boxTitle);
        return colorRgbValues;
    }


    private List<ArrayList<String>> parseColorKeyValue(String boxTitle) {
        List<ArrayList<String>> rgbPixels = new ArrayList<>();
        parser.getStringCoordinates(boxTitle.trim());
        y_Coordinates = parser.y_Coordinates;
        List<Integer> page_Numbers = parser.page_Numbers;
        for (int i = 0; i < y_Coordinates.size(); i++) {
            pageno = page_Numbers.get(i);
            List<String> hexCodesByregion = new ArrayList<>();
            hexCodesByregion.addAll(getRGBCellValue(i, boxTitle));
            rgbPixels.add((ArrayList<String>) hexCodesByregion);
        }
        return rgbPixels;
    }


    public List<String> getRGBCellValue(int i, String boxTitle) {
        if (boxTitle.matches("[A-Z][.].*"))
            return buildR2BackgroundColorRegionBetweenRows(parser, y_Coordinates.get(i), pageno);
        else
            return buildBackgroundColorRegionBetweenRows(parser, y_Coordinates.get(i), pageno);
    }

    public Multimap<String, List<String>> getMergeReportRowRGBValuesAllColumns(ArrayList<String> pdfLabels) {
        ArrayListMultimap<String, List<String>> cellColorsMap = ArrayListMultimap.create();
        List<List<String>> rowColorData = new ArrayList<>();
        String[] columnNames = mergeReportColumnsName.split(",");
        //String boxColor=null;

        for (String boxTitle : pdfLabels) {

            parser.getStringCoordinates(boxTitle.trim());
            y_Coordinates = parser.y_Coordinates;
            List<Integer> page_Numbers = parser.page_Numbers;
            for (int i = 0; i < y_Coordinates.size(); i++) {
                List<String> cellColor = new ArrayList<String>();
                pageno = page_Numbers.get(i);
                for (int colno = 0; colno < columnNames.length; colno++) {
                    // List<String> hexCodesByregion = new ArrayList<>();
                    String color = getSectionRGBCellValueSingleColorMergeReport(columnNames[colno], i);
                    cellColor.add(color);

                }
                cellColorsMap.put(boxTitle, cellColor);
                // rowColorData.add(i, cellColor);
            }

        }
        return cellColorsMap;

    }


    public List<String> getSectionRGBCellValue(int i, String boxTitle) {
        return buildBackgroundColorRegionBetweenRows(parser, y_Coordinates.get(i), pageno);
    }

    public String getSectionRGBCellValueSingleColorMergeReport(String columnName, int i) {
        return getRGBCellColorForMergeReport(columnName, parser, y_Coordinates.get(i), pageno);
    }

    public List<String> getRGBCellMergeValue(int i, String boxTitle) {
        if (boxTitle.matches("[A-Z][.].*"))
            return buildR2BackgroundColorRegionBetweenRows(parser, y_Coordinates.get(i), pageno);
        else
            return buildBackgroundColorMergeRegionBetweenRows(parser, y_Coordinates.get(i), pageno);
    }

    public List getVerificationPageNumberFormat() throws IOException {
        int er = parser.endPageNumber;
        List<String> pdfAllFooterDates = new ArrayList<>();
        for (int i = 0; i < er; i++) {
            String pdfAllReporterName = replaceLineBreakWithSpace(parseVerificationPageNumber(i).getColumnText(0).get(0)).trim();
//pdf ascii change
            byte[] ascii = pdfAllReporterName.getBytes(StandardCharsets.US_ASCII);
            String asciiString = new String(ascii, "UTF8");
            String pdfAllReporterNameconv = asciiString.replace("?", " ");
            pdfAllFooterDates.add(pdfAllReporterNameconv);
        }
        return pdfAllFooterDates;
    }

    public PdfTableStripper parseVerificationPageNumber(int pageNo) {


        region = verificationPageNumberFooter();
        return pdfDocumentLoader.setupDocument(region, 1, pageNo);

    }

    public PdfTableStripper parseVerificationdate(int pageNo) {


        region = verificationDate();
        return pdfDocumentLoader.setupDocument(region, 1, pageNo);

    }

    public List getVerificationDateFormat() throws IOException {
        int er = parser.endPageNumber;
        List<String> pdfAllFooterDates = new ArrayList<>();
        for (int i = 0; i < er; i++) {
            String pdfAllReporterName = replaceLineBreakWithSpace(parseVerificationdate(i).getColumnText(0).get(0)).trim();
//pdf ascii change
            byte[] ascii = pdfAllReporterName.getBytes(StandardCharsets.US_ASCII);
            String asciiString = new String(ascii, "UTF8");
            String pdfAllReporterNameconv = asciiString.replace("?", " ");
            pdfAllFooterDates.add(pdfAllReporterNameconv);
        }
        return pdfAllFooterDates;
    }

    public String getVerificationHeaderData(String boxTitle) {
        String box = (getHeadreLeft(1, boxTitle).getText(0, 0)).replace("\r\n", "").replace("\n", "");
        ;
        List<String> boxValue = new ArrayList<>();
        boxValue.add(box);
        return box;

    }

    public PdfTableStripper getHeadreLeft(int i, String boxTitle) {

        region = testregion(boxTitle, parser, pageno);
        return pdfDocumentLoader.setupDocument(region, 1, 1 - 1);
    }

    public Map<String, String> getTranslatedParsedValue(String columnNames) {
        Map<String, String> table = new HashMap<String, String>();
        String[] columns = columnNames.split(",");
        for (String columnName : columns) {
            String concatcolumnvalues = "";
            parser.getStringCoordinatesForTanslatedReport(columnName);
            x_Coordinates = parser.x_Coordinates;
            y_Coordinates = parser.y_Coordinates;
            List<Integer> page_Numbers = parser.page_Numbers;
            for (int i = 0; i < y_Coordinates.size(); i++) {
                try {
                    List<String> names = new ArrayList<String>();
                    pageno = page_Numbers.get(i);
                    region = buildHeaderRegionForTranslatedReport(parser, x_Coordinates.get(i), y_Coordinates.get(i), pageno);
                    String columnname = replaceLineBreakWithSpace(pdfDocumentLoader.setupDocument(region, 1, pageno - 1).getText(0, 0));
                    region = buildTranslatedReportRegion(parser, x_Coordinates.get(i), y_Coordinates.get(i), pageno);
                    pdfDocumentLoader.setupDocument(region, 1, pageno - 1);
                    String newcolumnData = "";
                    for (int rows = 0; rows < pdfDocumentLoader.rows; rows++) {
                        String rowdata = multiLineBreakWithSpace(pdfDocumentLoader.setupDocument(region, 1, pageno - 1).getText(rows, 0));
                        if (rows == 0) {
                            newcolumnData = rowdata;
                        } else {
                            newcolumnData = newcolumnData + "\n" + rowdata;
                        }
                        newcolumnData.trim();
                    }
                    concatcolumnvalues = concatcolumnvalues + newcolumnData;
                    //concatcolumnvalues.trim();
                    table.put(columnname, concatcolumnvalues.trim());
                } catch (Exception e) {
                    log.info(e.getMessage());
                }
            }
        }
        return table;
    }
}



















