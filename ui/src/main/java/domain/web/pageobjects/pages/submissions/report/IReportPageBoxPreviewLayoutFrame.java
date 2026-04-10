package domain.web.pageobjects.pages.submissions.report;

import com.google.common.collect.Multimap;
import utils.pdf.parsing.e2b.E2bregions;

import java.util.List;
import java.util.Map;


public interface IReportPageBoxPreviewLayoutFrame {

    IReportPageBoxPreviewLayoutFrame verifyIsReportPageBoxPreviewLayoutFrameDisplayed();

    IReportPageBoxPreviewLayoutFrame openReportInNewWindow();

    IReportPageBoxPreviewLayoutFrame verifyUserIsRestrictedToPreviewReport();

    IReportPageBoxPreviewLayoutFrame verifyDownloadReportButtonActive();

    IReportPageBoxPreviewLayoutFrame verifyPrintReportButtonActive();

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministartionReport(
            String roaCodeValue,
            String routeOfAdministrationCodeSystemVersionValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlDoesNotContainsDocumentsHeldBySender(String xmlText);


    IReportPageBoxPreviewLayoutFrame verifyXmlContainsValues(List<String> xmlText);

    IReportPageBoxPreviewLayoutFrame verifyXmlContainsDocuments(List<String> documentsName);

    IReportPageBoxPreviewLayoutFrame verifyXmlContainsTagValue(Map<String, String> map);

    IReportPageBoxPreviewLayoutFrame verifyXmlDoesntContainsTag(String tagName);

    IReportPageBoxPreviewLayoutFrame verifyXmlContainsDocumentBase64();

    IReportPageBoxPreviewLayoutFrame verifyXmlFormulationReport(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentReport(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentReportEDQM1(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue);

    IReportPageBoxPreviewLayoutFrame verifyXMLCausalitySourceText(
            String reporterCausalitySource, String reporterCausalitySourceValue,
            String companyCausalitySource, String companyCausalitySourceValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlFormulationCodeReport(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlFormulationFreeTextReport(
            String freeText);

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationFreeTextReport(
            String freeText);

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationNullFlavorValue(List<String> expectedValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlParentRouteOfAdministrationNullFlavorValue(List<String> expectedValue);

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentFreeTextReport(
            String freeText);

    IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentFreeTextReportDifferentCode(
            String freeText);

    IReportPageBoxPreviewLayoutFrame verifyE2BXmlReport(String tag, List<String> textToVerify, boolean presensOfData);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReport(String elementNumber,
            String data);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsValue(String elementNumber, String data);


    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsValue(String elementNumber, String data);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsValue(Map<String, String> value);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsValue(E2bregions e2bFileRegions, Multimap<String, String> r2Values);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVR(String data);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRFrame();

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsDVR(Map<String, String> map);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRErrors(String elementNumber,
            String data,
            String element2,
            String data2);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRErrorsNew(
            String elementNumber, String data);

    IReportPageBoxPreviewLayoutFrame verifyE2BDVRPdfReportContainsText(List<String> data);
    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRUILocationNew(
            String elementNumber, String data);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReport(Map<String, String> elementKeyValue,  boolean presenseOfData);

    IReportPageBoxPreviewLayoutFrame verifyROATags(
            String elementNumber1,
            String value1,
            String elementNumber2,
            String value2);

    IReportPageBoxPreviewLayoutFrame verifyROATags(
            String elementNumber1,
            List<String> value1,
            String elementNumber2,
            List<String> value2);

    IReportPageBoxPreviewLayoutFrame verifyR3PdfValue(Multimap<String, String> r3Values);

    IReportPageBoxPreviewLayoutFrame verifyR3PdfValue(Multimap<String, String> r3Values, Enum[] dataElement);

    IReportPageBoxPreviewLayoutFrame verifyR3XmlValue(Multimap<String, String> r3Values);

 /*   IReportPageBoxPreviewLayoutFrame verifyR3EMDRPdfValueFromPdfFile(E2bregions e2bFileRegions, Multimap<String, String> r3Values);

    IReportPageBoxPreviewLayoutFrame verifyR2HCClinicPdfValueFromPdfFile(E2bregions e2bFileRegions, Multimap<String, String> r3Values);

    IReportPageBoxPreviewLayoutFrame verifyR2SwissMedicPdfValueFromPdfFile(E2bregions e2bFileRegions, Multimap<String, String> r3Values);
*/
    IReportPageBoxPreviewLayoutFrame verifyElementInDecodedViewer(
            String elementNumber1, String value1, String value2);

    IReportPageBoxPreviewLayoutFrame verifyROAFreeText(
            String elementNumber1, String value1);

    IReportPageBoxPreviewLayoutFrame verifyROAFreeText(
            String elementNumber1, List<String> value1);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsValue(Map<String, String> value);

    IReportPageBoxPreviewLayoutFrame verifyE2BPDfReportForData(Map<String, String> dataShouldPresent, Map<String, String> dataShouldNotPresent);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDocuments(String tag, List<String> documentsName);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportDoesntContainsDocuments(String tag);

    IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportType(String value);

    IReportPageBoxPreviewLayoutFrame verifyE2BR3ReportContainText(List<String> textToVerify);

    IReportPageBoxPreviewLayoutFrame verifyMedWatchReportContainText(List<String> textToVerify);

    IReportPageBoxPreviewLayoutFrame downloadReport();
    IReportPageBoxPreviewLayoutFrame downloadE2BDecodedViewerReport();

    IReportPageBoxPreviewLayoutFrame verifyCIOMSReportContainText(List<String> textToVerify);

    IReportPageBoxPreviewLayoutFrame verifyCIOMSReportContainTextNew(List<String> textToVerify);


}
