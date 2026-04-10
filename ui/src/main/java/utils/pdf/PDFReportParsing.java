package utils.pdf;

import com.aventstack.extentreports.Status;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import data.enums.reports.MergeReportColorCoding;
import lombok.extern.java.Log;
import org.testng.Assert;
import reporting.CustomOperations.PdfAssertionUtil;
import reporting.ExtentReports.ExtentTestManager;
import utils.pdf.parsing.e2b.E2bregions;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static data.constans.UIStrings.C;
import static data.constans.UIStrings.I;

@Log
public class PDFReportParsing implements IPDFReportParsing {

    PdfAssertionUtil reportutil= new PdfAssertionUtil();
    Multimap<String, String> parsedPdfData;
    Multimap<String, List<String>> parsedPdfDataForMergeReport;
    Multimap<String, String> transformedJSONData;
    //DataParserJSON jsonParser = new DataParserJSON();
    Map<String, String> parsedPdfDataForTranslatedReport;

    @Override
    public IPDFReportParsing verificationReportSorting(E2bregions pdfregion, List<String> expectedSortedTagsList) {

        String[] actualSortedTags = pdfregion.getVerfificationReportSortedTagsFormat();
        return null;
    }

    @Override
    public IPDFReportParsing verificationPageHeader() {
        return null;
    }

    @Override
    public IPDFReportParsing compareR3JsonAndPdf(E2bregions e2bregion, Multimap<String, String> pdfDataPath) {
        Multimap<String, String> r3ParseDataFrompdf = ArrayListMultimap.create();
        for (String dataElement : pdfDataPath.keySet()) {
            List<String> pdfPaths = (List<String>) pdfDataPath.get(dataElement);
            for (int i = 0; i < pdfPaths.size(); i++) {
                List<String> pdfText = e2bregion.getKeyValueFromPdf(pdfPaths.get(i));
                for(int j=0; j<pdfText.size();j++){
                    r3ParseDataFrompdf.put(dataElement, pdfText.get(j));
                }

            }

        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing parsingTranslatedPdfReport(E2bregions e2bregions, String titleName) {

        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing sortedTagsFormat(E2bregions e2bregion, List<String> expectedSortedTagsList) {
        String[] actualSortedTags = e2bregion.getE2BSortedTagsFormat();
        List<String> allSubheadingsName = e2bregion.getAllSubheadings();
        //List<String> expectedSortedTagsList = Arrays.asList(data.split(","));
        List<Integer> actualSortedTagIndexValue = new ArrayList<>();
        int subHeader = 0;
        for (String pdfSectionSortedElement : actualSortedTags) {
            //actualSortedTagIndexValue.clear();
            String pdfSectionSortedElements= pdfSectionSortedElement.replace("ElementNumber,","").trim();
            String[] pdfActualElements = pdfSectionSortedElements.split(",");
            for (String eachTag : pdfActualElements) {
                int index = expectedSortedTagsList.indexOf(eachTag.trim());
                if (index < 0 || allSubheadingsName.get(subHeader).matches(".*[(].*[)].*")) {
                    ExtentTestManager.getTest().log(Status.FAIL, "Either element with tag name [" + eachTag.trim() + "] is not present" +
                            " or Sub-Heading " + allSubheadingsName.get(subHeader) + " contain Tag");
                } else {
                    actualSortedTagIndexValue.add(index);
                }
            }
            List<Integer> tagIndex = new ArrayList<>();
            tagIndex.addAll(actualSortedTagIndexValue.stream().sorted().collect(Collectors.toList()));
            List<String> ExpectedResult = new ArrayList<>();
            tagIndex.stream().forEach(x -> ExpectedResult.add(expectedSortedTagsList.get(x)));
            String ExpectedElements=ExpectedResult.toString().replace("[","").replace("]","");
            reportutil.pdfAssertion(actualSortedTagIndexValue.stream().sorted().collect(Collectors.toList()).equals(actualSortedTagIndexValue), ExpectedElements.trim(), pdfSectionSortedElements.trim(), allSubheadingsName.get(subHeader));
            subHeader++;
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing pdfParsingR3(E2bregions pdfregion, Multimap<String, String> parsedLabelName) {
        parsedPdfData=pdfregion.pdfReportParsingR3(parsedLabelName);
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing pdfParsingR2(E2bregions pdfregion, Multimap<String, String> parsedLabelName) {
        parsedPdfData=pdfregion.pdfReportParsingR2(parsedLabelName);
        return E2BPageFactory.getE2BR3PageObject();
    }



    @Override
    public Multimap<String, List<String>>  pdfParsingMergeReport(E2bregions pdfregion,  Multimap<String, String> parsedLabelName) {
        parsedPdfDataForMergeReport=pdfregion.getMergeReportParsedValue(parsedLabelName);
        return parsedPdfDataForMergeReport;
    }

    @Override
    public Multimap<String, List<String>> pdfMergeReportRGBColorAllColumns(E2bregions pdfregion, ArrayList<String> pdfLabels) {
        parsedPdfDataForMergeReport=pdfregion.getMergeReportRowRGBValuesAllColumns(pdfLabels);
        return parsedPdfDataForMergeReport;
    }


    @Override
    public Multimap<String, List<String>>  getDiffReportIntakeValuesFromPdf(E2bregions pdfregion, Multimap<String, String> parsedLabelName) {
        return null;
    }

    @Override
    public Multimap<String, String>  getPdfData() {

        return parsedPdfData;
    }



   /* @Override
    public IPDFReportParsing jsonDataTransformR2(String jsonFilePath, Multimap<String, String> jsonPathData, Multimap<String, String> jsonParsedData) {
        transformedJSONData = jsonParser.dataTransformationJSONR2(jsonFilePath, jsonPathData, jsonParsedData);
        return E2BPageFactory.getE2BR3PageObject();
    }
*/
    @Override
    public IPDFReportParsing dataTransformR3(String jsonFilePath, Multimap<String, String> jsonPathDataElement, Multimap<String, String> jsonData) {

        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public Multimap<String, String> getTransformedJsonDataR2() {
        return transformedJSONData;
    }

    @Override
    public IPDFReportParsing pdfDataParsingMultiLine(E2bregions pdfRegion, Multimap<String, String> pdfParsedData, Multimap<String, String> parsedLabelName, Multimap<String, String> customConfigColumn) {

       // parsedPdfData=pdfRegion.getMltiLineKeyValueFromPdf(pdfRegion, pdfParsedData, parsedLabelName, customConfigColumn);
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public Map<String,String> pdfParsingTranslatedReport(E2bregions pdfregion, String parsedLabelName) {
        parsedPdfDataForTranslatedReport=pdfregion.getTranslatedParsedValue( parsedLabelName);
        return parsedPdfDataForTranslatedReport;
    }

    @Override
    public IPDFReportParsing verifyReportFieldIsGreyColoredAtIndex(File summaryReport, String field, int index) {
        E2bregions e2bparser = new E2bregions(summaryReport);
        ArrayList<String> fieldLabel = new ArrayList<>();
        fieldLabel.add(field);
        Multimap<String, List<String>> parsedPdfDataBGColor;
        IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
        parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldLabel);
        Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
        List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
        log.info(collect.get(index - 1).toString());
        log.info("[" + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + "]");
        Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + "]");
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifyDifferenceReportFieldIsRedColoredAtIndex(File differenceReport, String field, int index) {
        E2bregions e2bparser = new E2bregions(differenceReport);
        ArrayList<String> fieldName = new ArrayList<>();
        fieldName.add(field);
        Multimap<String, List<String>> parsedPdfDataBGColor;
        IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
        parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
        Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
        List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
        log.info(collect.get(index - 1).toString());
        log.info("[" + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + "]");
        Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + "]");
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifyDifferenceReportFieldIsRedColoredAtIndex(File differenceReport, List<String> fields, int index) {
        for (String field : fields) {
            E2bregions e2bparser = new E2bregions(differenceReport);
            ArrayList<String> fieldName = new ArrayList<>();
            fieldName.add(field);
            Multimap<String, List<String>> parsedPdfDataBGColor;
            IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
            parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
            Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
            List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
            log.info(collect.get(index - 1).toString());
            log.info("[" + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + "]");
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + "]");
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifySummaryReportFieldIsRedColoredAtIndex(File summaryReport, String field, char fieldSelected, int index) {
        E2bregions e2bparser = new E2bregions(summaryReport);
        ArrayList<String> fieldName = new ArrayList<>();
        fieldName.add(field);
        Multimap<String, List<String>> parsedPdfDataBGColor;
        IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
        parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
        Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
        List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
        log.info(collect.get(index - 1).toString());
        if (fieldSelected==C) {
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.LIGHT_RED.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        }else if(fieldSelected==I) {
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.LIGHT_RED.getColor() + ", " + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        }        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifySummaryReportFieldIsRedColoredAtIndex(File summaryReport, List<String> fields, int index) {
        for (String field : fields) {
            E2bregions e2bparser = new E2bregions(summaryReport);
            ArrayList<String> fieldName = new ArrayList<>();
            fieldName.add(field);
            Multimap<String, List<String>> parsedPdfDataBGColor;
            IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
            parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
            Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
            List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
            log.info(collect.get(index - 1).toString());
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.RED.getColor() + ", " + MergeReportColorCoding.LIGHT_RED.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifySummaryReportFieldIsGreyColoredAtIndex(File summaryReport, List<String> fields, int index) {
        for (String field : fields) {
            E2bregions e2bparser = new E2bregions(summaryReport);
            ArrayList<String> fieldName = new ArrayList<>();
            fieldName.add(field);
            Multimap<String, List<String>> parsedPdfDataBGColor;
            IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
            parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
            Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
            List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
            log.info(collect.get(index - 1).toString());
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifyDifferenceReportFieldIsGreenColoredAtIndex(File differenceReport, String field, int index) {
        E2bregions e2bparser = new E2bregions(differenceReport);
        ArrayList<String> fieldName = new ArrayList<>();
        fieldName.add(field);
        Multimap<String, List<String>> parsedPdfDataBGColor;
        IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
        parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
        Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
        List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
        log.info(collect.get(index - 1).toString());
        log.info("[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + "]");
        Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + "]");
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifySummaryReportFieldIsGreenColoredAtIndex(File summaryReport, List<String> fields, int index) {
        for (String field : fields) {
            E2bregions e2bparser = new E2bregions(summaryReport);
            ArrayList<String> fieldName = new ArrayList<>();
            fieldName.add(field);
            Multimap<String, List<String>> parsedPdfDataBGColor;
            IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
            parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
            Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
            List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
            log.info(collect.get(index - 1).toString());
            log.info("[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + "]");
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.LIGHT_GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifyDifferenceReportFieldIsGreenColoredAtIndex(File differenceReport, List<String> fields, int index) {
        for (String field : fields) {
            E2bregions e2bparser = new E2bregions(differenceReport);
            ArrayList<String> fieldName = new ArrayList<>();
            fieldName.add(field);
            Multimap<String, List<String>> parsedPdfDataBGColor;
            IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
            parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
            Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
            List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
            log.info(collect.get(index - 1).toString());
            log.info("[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + "]");
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + "]");
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifyDifferenceReportFieldIsGreyColoredAtIndex(File differenceReport, List<String> fields, int index) {
        for (String field : fields) {
            E2bregions e2bparser = new E2bregions(differenceReport);
            ArrayList<String> fieldName = new ArrayList<>();
            fieldName.add(field);
            Multimap<String, List<String>> parsedPdfDataBGColor;
            IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
            parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
            Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
            List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
            log.info(collect.get(index - 1).toString());
            log.info("[" + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + "]");
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + "]");
        }
        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifySummaryReportFieldIsGreenColoredAtIndex(File summaryReport, String field, Character fieldSelected, int index) {
        E2bregions e2bparser = new E2bregions(summaryReport);
        ArrayList<String> fieldName = new ArrayList<>();
        fieldName.add(field);
        Multimap<String, List<String>> parsedPdfDataBGColor;
        IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
        parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
        Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
        List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
        log.info(collect.get(index - 1).toString());
        log.info("[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + "]");
        if (fieldSelected==C) {
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.LIGHT_GREEN.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        } else if (fieldSelected==I) {
            Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.LIGHT_GREEN.getColor() + ", " + MergeReportColorCoding.GREEN.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        }        return E2BPageFactory.getE2BR3PageObject();
    }

    @Override
    public IPDFReportParsing verifySummaryReportFieldIsGreyColoredAtIndex(File summaryReport, String field, int index) {
        E2bregions e2bparser = new E2bregions(summaryReport);
        ArrayList<String> fieldName = new ArrayList<>();
        fieldName.add(field);
        Multimap<String, List<String>> parsedPdfDataBGColor;
        IPDFReportParsing pdfpageObject = E2BPageFactory.getE2BR3PageObject();
        parsedPdfDataBGColor = pdfpageObject.pdfMergeReportRGBColorAllColumns(e2bparser, fieldName);
        Collection<List<String>> colorCodeList = parsedPdfDataBGColor.asMap().get(field);
        List<List<String>> collect = colorCodeList.stream().collect(Collectors.toList());
        Assert.assertEquals(collect.get(index - 1).toString(), "[" + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.GREY.getColor() + ", " + MergeReportColorCoding.WHITE.getColor() + "]");
        return E2BPageFactory.getE2BR3PageObject();
    }
}
