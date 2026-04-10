package utils.pdf;

import com.google.common.collect.Multimap;
import utils.pdf.parsing.e2b.E2bregions;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface IPDFReportParsing {

    public IPDFReportParsing verificationReportSorting(E2bregions pdfregion, List<String> expectedSortedTagsList);

    public IPDFReportParsing verificationPageHeader();

    public IPDFReportParsing compareR3JsonAndPdf(E2bregions e2bregion, Multimap<String, String> pdfDataPath);

    public IPDFReportParsing parsingTranslatedPdfReport(E2bregions e2bregions, String titleName);

    public IPDFReportParsing sortedTagsFormat(E2bregions pdfregion, List<String> expectedSortedTagsList);

    public IPDFReportParsing pdfParsingR3(E2bregions pdfregion, Multimap<String, String> parsedLabelName);

    public IPDFReportParsing pdfParsingR2(E2bregions pdfregion, Multimap<String, String> parsedLabelName);

    public Multimap<String, List<String>> pdfParsingMergeReport(E2bregions pdfregion, Multimap<String, String> parsedLabelName);

    public Multimap<String, List<String>> pdfMergeReportRGBColorAllColumns(E2bregions pdfregion, ArrayList<String> pdfLabels);

    public Multimap<String, List<String>> getDiffReportIntakeValuesFromPdf(E2bregions pdfregion, Multimap<String, String> parsedLabelName);

    public IPDFReportParsing dataTransformR3(String jsonFilePath, Multimap<String, String> jsonPathDataElement, Multimap<String, String> jsonParsedData);

    // public IPDFReportParsing jsonDataTransformR2(String jsonFilePath, Multimap<String, String> jsonPathDataElement, Multimap<String, String> jsonParsedData);

    public Multimap<String, String> getPdfData();

    public Multimap<String, String> getTransformedJsonDataR2();

    public IPDFReportParsing pdfDataParsingMultiLine(E2bregions pdfRegion, Multimap<String, String> pdfParsedData, Multimap<String, String> parsedLabelName, Multimap<String, String> customConfigColumn);

    public Map<String, String> pdfParsingTranslatedReport(E2bregions pdfregion, String reportColumns);

    IPDFReportParsing verifyReportFieldIsGreyColoredAtIndex(File summaryReport, String field, int index);

    IPDFReportParsing verifyDifferenceReportFieldIsRedColoredAtIndex(File differenceReport, String field, int index);

    IPDFReportParsing verifyDifferenceReportFieldIsRedColoredAtIndex(File differenceReport, List<String> fields, int index);

    IPDFReportParsing verifySummaryReportFieldIsRedColoredAtIndex(File summaryReport, String field, char fieldSelected, int index);

    IPDFReportParsing verifySummaryReportFieldIsRedColoredAtIndex(File summaryReport, List<String> fields, int index);

    IPDFReportParsing verifySummaryReportFieldIsGreyColoredAtIndex(File summaryReport, List<String> fields, int index);

    IPDFReportParsing verifyDifferenceReportFieldIsGreenColoredAtIndex(File differenceReport, String field, int index);

    IPDFReportParsing verifyDifferenceReportFieldIsGreyColoredAtIndex(File differenceReport, List<String> fields, int index);

    IPDFReportParsing verifySummaryReportFieldIsGreenColoredAtIndex(File summaryReport, String field, Character fieldSelected, int index);

    IPDFReportParsing verifySummaryReportFieldIsGreenColoredAtIndex(File summaryReport, List<String> fields, int index);

    IPDFReportParsing verifyDifferenceReportFieldIsGreenColoredAtIndex(File differenceReport, List<String> fields, int index);

    IPDFReportParsing verifySummaryReportFieldIsGreyColoredAtIndex(File summaryReport, String field, int index);
}
