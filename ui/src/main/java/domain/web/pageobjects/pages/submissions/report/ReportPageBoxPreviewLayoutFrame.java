package domain.web.pageobjects.pages.submissions.report;

import com.codeborne.selenide.*;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import data.constans.UIStrings;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import goals.SynapseRT;
import helpers.EnvironmentHelper;
import org.assertj.core.api.Assertions;
import org.testng.Assert;
import reporting.CustomOperations.CustomTableExtentReport;
import reporting.ExtentReports.ExtentTestManager;
import synapsert.models.TestArtifactsCollection;
import utils.*;
import utils.pdf.parsing.e2b.E2bregions;

import java.io.File;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.SystemProperties.DRIVER_TYPE;
import static utils.JavaScriptFunction.jsClick;

public class ReportPageBoxPreviewLayoutFrame implements IReportPageBoxPreviewLayoutFrame {
    String csPackageName = EnvironmentHelper.ENV.getCSNameSpace();
    private final SelenideElement parent = $x("//div[contains(@class, '" + csPackageName + "BoxAttachmentViewer')]//ancestor::div[contains(@class, 'modal-body')]"),
            printButton = $$("button.bp-btn-print").find(visible),
    //            downloadButton = $("button.bp-btn-download"),
    e2BViewer = parent.$("a[data-label='E2B Viewer']"),
            reportPreview = parent.$("a[data-label='Report Preview']"),
            canvasFrame = $x("//iframe[contains(@title, 'Canvas IFrame for application')]"),
            reportParent = $("div.textLayer"),
            previewContainer = $x(".//div[contains(@class, 'bp-container')]//code"),
            openInNewWindowButton = parent.$$("button").find(Condition.exactText("Open In New Window"));

    private SelenideElement downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");

    private final ElementsCollection frames = $$x(".//iframe");
    private final ElementsCollection framesE2b = $$x("(//div[@class='slds-tabs_scoped'])[1]//iframe[contains(@title, 'Box Preview')]");

    private E2BXMLParser getE2BXmlParser() {
        return new E2BXMLParser(previewContainer);
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyIsReportPageBoxPreviewLayoutFrameDisplayed() {
        parent.shouldBe(visible);
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame openReportInNewWindow() {
        openInNewWindowButton.shouldBe(visible, Duration.ofSeconds(300)).click();
        SeleniumUtils.switchToNewTab();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyUserIsRestrictedToPreviewReport() {
        parent.shouldHave(text(UIStrings.INSUFFICIENT_PRIVILEGES));
        parent.shouldHave(text(UIStrings.PII_RESTRICTION_MESSAGE));
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyDownloadReportButtonActive() {
        Selenide.sleep(6000);
        System.out.println($$("button"));
        downloadButton.shouldHave(enabled);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyPrintReportButtonActive() {
        printButton.shouldHave(enabled);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministartionReport(
            String roaCodeValue,
            String routeOfAdministrationCodeSystemVersionValue) {
        WaitUtils.waitForSpinnerToDisappear();;
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationCodeValue()).contains(roaCodeValue);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationCodeSystemVersionValue()).contains(routeOfAdministrationCodeSystemVersionValue);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlDoesNotContainsDocumentsHeldBySender(String xmlText) {
        Selenide.sleep(5000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        File downloadedFile = FileUtils.getLastModifiedFileForReport();
        String xmlDocument = new GetXmlTagValue().getXmlAsString(downloadedFile);
        Assertions.assertThat(xmlDocument).describedAs("XML document should not contain text: " + xmlText).doesNotContain(xmlText);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlContainsValues(List<String> xmlText) {
        Selenide.sleep(5000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);

        downloadButton.shouldBe(exist).execute(jsClick());
        Selenide.sleep(10000);

        File downloadedFile = FileUtils.getLastModifiedFileForReport();
        String xmlDocument = new GetXmlTagValue().getXmlAsString(downloadedFile);

        TestContext.setDownloadedFile(downloadedFile);

        xmlText.forEach(text -> {
            Assertions.assertThat(xmlDocument).describedAs("XML document should contain text: " + xmlText).contains(text);
        });

        Selenide.switchTo().defaultContent();

        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlContainsDocuments(List<String> documentsName) {
        Selenide.sleep(5000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        File downloadedFile = FileUtils.getLastModifiedFileForReport();
        String xmlDocument = new GetXmlTagValue().getXmlAsString(downloadedFile);
        documentsName.forEach(documentName -> {
            Assertions.assertThat(new GetXmlTagValue().getAllXmlTags(xmlDocument, "title")).contains(documentName);
        });
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlContainsTagValue(Map<String, String> map) {
        Selenide.sleep(5000);
        reportPreview.click(ClickOptions.usingJavaScript());
        Selenide.sleep(5000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        File downloadedFile = FileUtils.getLastModifiedFileForReport();
        String xmlDocument = new GetXmlTagValue().getXmlAsString(downloadedFile);
        map.forEach((k, v) -> Assertions.assertThat(new GetXmlTagValue().getAllXmlTags(xmlDocument, k)).contains(v));
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlDoesntContainsTag(String tagName) {
        Selenide.sleep(5000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        File downloadedFile = FileUtils.getLastModifiedFileForReport();
        Assertions.assertThat(new GetXmlTagValue().getXmlAsString(downloadedFile)).doesNotContain(tagName);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlContainsDocumentBase64() {
        File downloadedFile = FileUtils.getLastModifiedFileForReport();
        String xmlDocument = new GetXmlTagValue().getXmlAsString(downloadedFile);
        Assertions.assertThat(new GetXmlTagValue().getAllXmlTags(xmlDocument, "text").size()).isGreaterThanOrEqualTo(4);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }


    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlFormulationReport(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationCodeValue()).contains(roaCodeValue);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationCodeSystemVersionValue()).contains(routeOfAdministrationCodeSystemVersionValue);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentReport(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationParenTCodeFreeText()).contains(roaCodeValue);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationParenTCodeSystemValueFreeText()).contains(routeOfAdministrationCodeSystemVersionValue);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentReportEDQM1(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationParenTCodeEDQM1()).contains(roaCodeValue);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationParenTCodeSystemValueEDQM1()).contains(routeOfAdministrationCodeSystemVersionValue);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXMLCausalitySourceText(
            String reporterCausalitySource, String reporterCausalitySourceValue,
            String companyCausalitySource, String companyCausalitySourceValue) {

        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);

        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));

        Map<String, String> map = getE2BXmlParser().getXMLCausalitySourceText();
        Assertions.assertThat(map.get(reporterCausalitySource)).isEqualTo(reporterCausalitySourceValue);
        Assertions.assertThat(map.get(companyCausalitySource)).isEqualTo(companyCausalitySourceValue);
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlFormulationCodeReport(
            String roaCodeValue, String routeOfAdministrationCodeSystemVersionValue) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Assertions.assertThat(getE2BXmlParser().getXMLFormulationCode()).contains(roaCodeValue);
        Assertions.assertThat(getE2BXmlParser().getXMLFormulationCodeSystemVersion()).contains(routeOfAdministrationCodeSystemVersionValue);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlFormulationFreeTextReport(
            String freeText) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(10000);
        Assertions.assertThat(getE2BXmlParser().getXMLFormulationFreeText()).contains(freeText);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }


    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationFreeTextReport(
            String freeText) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(15000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(15000);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationFreeText()).contains(freeText);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationNullFlavorValue(List<String> expectedValue) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(15000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(15000);
        for (int i = 0; i < expectedValue.size(); i++) {
            Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationNullFlavorValue()).contains(expectedValue.get(i));
        }
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlParentRouteOfAdministrationNullFlavorValue(List<String> expectedValue) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(15000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(15000);
        for (int i = 0; i < expectedValue.size(); i++) {
            Assertions.assertThat(getE2BXmlParser().getXMLParentRouteOfAdministrationNullFlavorValue()).contains(expectedValue.get(i));
        }
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentFreeTextReport(
            String freeText) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(10000);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationParentFreeText()).contains(freeText);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyXmlRouteOfAdministrationParentFreeTextReportDifferentCode(
            String freeText) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(10000);
        Assertions.assertThat(getE2BXmlParser().getXMLRouteOfAdministrationParentFreeTextDifferentCode()).contains(freeText);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BXmlReport(String tag, List<String> textToVerify, boolean presensOfData) {

        $$x(".//iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));

/*        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));*/
        Selenide.sleep(10000);
        Assertions.assertThat(getE2BXmlParser().verifyIfTextPresent(tag, textToVerify)).isEqualTo(presensOfData);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReport(String elementNumber,
                                                               String data) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(1));
        Selenide.switchTo().frame(frames.get(0));

        downloadButton.should(visible, Duration.ofSeconds(60)).click();
        Assertions.assertThat(new E2bregions(FileUtils.getLastModifiedFileForReport()).getR2KeyValueFromPdf(elementNumber)).doesNotContain(data);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsValue(String elementNumber, String data) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        openReportInNewWindow();

        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));

        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));

        downloadButton.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(60)).click();
        Assertions.assertThat(new E2bregions(FileUtils.getLastModifiedFileForReport()).getR2KeyValueFromPdf(elementNumber))
                .contains(data);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsValue(String elementNumber, String data) {
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());

        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));

        Selenide.sleep(2000);
        downloadButton = $x(".//button[@title='Download']");
        downloadButton.execute(jsClick());
        Selenide.sleep(4000);
        Assertions.assertThat(new E2bregions(FileUtils.getLastModifiedFileForReport()).getR2KeyValueFromPdf(elementNumber))
                .doesNotContain(data);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsValue(Map<String, String> value){
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(20000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        value.forEach((k, v) -> {
            Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(k)).doesNotContain(v);
        });
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsValue(E2bregions e2bFileRegions, Multimap<String, String> r2Values) {
        for(String elementNumber : r2Values.keySet()){
            Assertions.assertThat(e2bFileRegions.getR2KeyValueFromPdf(elementNumber).toString())
                    .doesNotContain(r2Values.get(elementNumber));
        }
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();

    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVR(String data) {
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(2).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(10000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(10000);
        File medwatchFile = FileUtils.getLastModifiedFileForReport();
        Assertions.assertThat(new E2bregions(medwatchFile).getallValueFromPdf().get(0)
                .replaceAll("[\\r\\n]+", "")).contains(data.replaceAll("[\\r\\n]+", ""));
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRFrame() {
        $$("iframe").shouldHave(CollectionCondition.sizeLessThanOrEqual(2));
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportNotContainsDVR(Map<String, String> map) {
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist,Duration.ofSeconds(90)));

        Selenide.sleep(5000);
        downloadButton = $x(".//button[@title='Download']");
        downloadButton.execute(jsClick());
        Selenide.sleep(10000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        map.forEach((key, value) -> Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(key))
                .doesNotContain(value));
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRErrors(
            String elementNumber,
            String data,
            String element2,
            String data2) {
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        Selenide.sleep(5000);
        downloadButton.shouldBe(visible, Duration.ofSeconds(60)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(elementNumber))
                .contains(data);
        Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(element2))
                .contains(data2);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRErrorsNew(
            String elementNumber,
            String data) {
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        Selenide.sleep(5000);
        downloadButton.shouldBe(visible, Duration.ofSeconds(60)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(elementNumber).toString())
                .contains(data);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BDVRPdfReportContainsText(List<String> data) {
        Selenide.sleep(2000);
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        Selenide.sleep(2000);
        downloadButton.shouldBe(visible, Duration.ofSeconds(60)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        data.forEach(text ->  Assertions.assertThat(e2bregions.getallValueFromPdf().get(0)
                .replaceAll("[\\r\\n]+","")).contains(text.replaceAll("[\\r\\n]+","")));
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDVRUILocationNew(
            String elementNumber,
            String data) {
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(90));
        Selenide.switchTo().frame(frames.get(0));
        Selenide.sleep(5000);
        downloadButton.shouldBe(visible, Duration.ofSeconds(60)).click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(elementNumber))
                .contains(data);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReport(Map<String, String> elementKeyValue, boolean presense) {
        e2BViewer.click(ClickOptions.usingJavaScript());

        Selenide.sleep(5000);

        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.sleep(2000);

        downloadButton = $x(".//button[@title='Download']");
        downloadButton.shouldBe(exist).click();
        Selenide.sleep(10000);

        Iterator<Map.Entry<String, String>> itr = elementKeyValue.entrySet().iterator();

        File downloadedFile = FileUtils.getLastModifiedFileForReport();

        E2bregions e2bregions = new E2bregions(downloadedFile);

        TestContext.setDownloadedFile(downloadedFile);

        while (itr.hasNext()) {
            Map.Entry<String, String> entry = itr.next();
            Assert.assertEquals(e2bregions.getR2KeyValueFromPdf(entry.getKey())
                            .get(0).equals(entry.getValue()), presense,
                    "Expected Value : " + entry.getValue() + ", Actual Value in PDF : " + e2bregions.getR2KeyValueFromPdf(entry.getKey())
                            .get(0));
        }

        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyROATags(
            String elementNumber1,
            String value1,
            String elementNumber2,
            String value2) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        Multimap<String, String> roaMap = ArrayListMultimap.create();
        roaMap.put(elementNumber1, elementNumber1);
        roaMap.put(elementNumber2, elementNumber2);
        var mapFromFile = new E2bregions(FileUtils.getLastModifiedFileForReport()).pdfReportParsingR3(roaMap);
        Assertions.assertThat(mapFromFile.get(elementNumber1).toString()).contains(value1);
        Assertions.assertThat(mapFromFile.get(elementNumber2).toString()).contains(value2);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyROATags(String elementNumber1, List<String> value1, String elementNumber2, List<String> value2) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        Multimap<String, String> roaMap = ArrayListMultimap.create();
        roaMap.put(elementNumber1, elementNumber1);
        roaMap.put(elementNumber2, elementNumber2);
        var mapFromFile = new E2bregions(FileUtils.getLastModifiedFileForReport()).pdfReportParsingR3(roaMap);

        for (int i = 0; i < value1.size(); i++) {
            Assert.assertTrue((mapFromFile.get(elementNumber1).toString()).contains(value1.get(i)),
                    "Value mismatched. Expected -> " + value1.get(i) + " Actual Value -> "
                            + mapFromFile.get(elementNumber1).toString());
        }

        for (int i = 0; i < value2.size(); i++) {
            Assert.assertTrue((mapFromFile.get(elementNumber2).toString()).contains(value2.get(i)),
                    "Value mismatched. Expected -> " + value2.get(i) + " Actual Value -> "
                            + mapFromFile.get(elementNumber2).toString());
        }

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyR3PdfValue(Multimap<String, String> r3Values) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        //Add R3 PDF value verification

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyR3PdfValue(Multimap<String, String> r3Values, Enum[] dataElement) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        //Add R3 PDF value verification

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyR3XmlValue(Multimap<String, String> r3Values) {
        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        //Add R3 Xml value verification

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }


/*
    @Override
    public IReportPageBoxPreviewLayoutFrame verifyR3EMDRPdfValueFromPdfFile(E2bregions e2bFileRegions, Multimap<String, String> r3Values) {
        CustomTableExtentReport extentReport = new CustomTableExtentReport();
       // e2bFileRegions.pdfReportParsingR3(r3Values);
        var mapFromFile = e2bFileRegions.pdfReportParsingR3EMDR(r3Values);
        TwoDArrayFormationForExtentReportTable reportTable= new TwoDArrayFormationForExtentReportTable();

        String[][] reportTableData= reportTable.dataForExtentReport(r3Values, mapFromFile, 4);
        String xml= extentReport.getMarkup(reportTableData, "Data Element,Expected Value, Actual(PDF) Value,Result");
        ExtentTestManager.getTest().createNode("Comparison Data Table -> PDF vs Expected Map", "Tabular View of Data").info(xml);

        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyR2HCClinicPdfValueFromPdfFile(E2bregions e2bFileRegions, Multimap<String, String> r2Values) {
        CustomTableExtentReport extentReport = new CustomTableExtentReport();
        // e2bFileRegions.pdfReportParsingR3(r3Values);
        var mapFromFile = e2bFileRegions.pdfReportParsingR2HCClinic(r2Values);
        TwoDArrayFormationForExtentReportTable reportTable= new TwoDArrayFormationForExtentReportTable();

        String[][] reportTableData= reportTable.dataForExtentReport(r2Values, mapFromFile, 4);
        String xml= extentReport.getMarkup(reportTableData, "Data Element,Expected Value, Actual(PDF) Value,Result");
        ExtentTestManager.getTest().createNode("Comparison Data Table -> PDF vs Expected Map", "Tabular View of Data").info(xml);

        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyR2SwissMedicPdfValueFromPdfFile(E2bregions e2bFileRegions, Multimap<String, String> r2Values) {
        CustomTableExtentReport extentReport = new CustomTableExtentReport();

        var mapFromFile = e2bFileRegions.pdfReportParsingR2SwissMedic(r2Values);
        TwoDArrayFormationForExtentReportTable reportTable= new TwoDArrayFormationForExtentReportTable();

        String[][] reportTableData= reportTable.dataForExtentReport(r2Values, mapFromFile, 4);
        String xml= extentReport.getMarkup(reportTableData, "Data Element,Expected Value, Actual(PDF) Value,Result");
        ExtentTestManager.getTest().createNode("Comparison Data Table -> PDF vs Expected Map", "Tabular View of Data").info(xml);

        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }
*/

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyElementInDecodedViewer(
            String elementNumber1, String value1, String value2) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));

        Selenide.sleep(2000);
        downloadButton = $x(".//button[@title='Download']");
        downloadButton.execute(jsClick());
        Selenide.sleep(4000);
        Multimap<String, String> roaMap = ArrayListMultimap.create();
        roaMap.put(elementNumber1, elementNumber1);
        var mapFromFile = new E2bregions(FileUtils.getLastModifiedFileForReport()).pdfReportParsingR3(roaMap);
        Assertions.assertThat(mapFromFile.get(elementNumber1).toString()).contains(value1);
        Assertions.assertThat(mapFromFile.get(elementNumber1).toString()).contains(value2);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyROAFreeText(
            String elementNumber1,
            String value1) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(20000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        Multimap<String, String> roaMap = ArrayListMultimap.create();
        roaMap.put(elementNumber1, elementNumber1);
        var mapFromFile = new E2bregions(FileUtils.getLastModifiedFileForReport()).pdfReportParsingR3(roaMap);
        Assertions.assertThat(mapFromFile.get(elementNumber1).toString()).contains(value1);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyROAFreeText(String elementNumber1, List<String> expectedValues) {
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(20000);

        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));

        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);

        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);

        Multimap<String, String> roaMap = ArrayListMultimap.create();
        roaMap.put(elementNumber1, elementNumber1);
        var mapFromFile = new E2bregions(FileUtils.getLastModifiedFileForReport()).pdfReportParsingR3(roaMap);

        for (int i = 0; i < expectedValues.size(); i++) {
            Assert.assertTrue((mapFromFile.get(elementNumber1).toString()).contains(expectedValues.get(i)),
                    "Value mismatched. Expected -> " + expectedValues.get(i) + " Actual Value -> "
                            + mapFromFile.get(elementNumber1).toString());
        }

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsValue(Map<String, String> value) {
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));

        Selenide.sleep(2000);
        downloadButton = $x(".//button[@title='Download']");
        downloadButton.execute(jsClick());

        Selenide.sleep(14000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        value.forEach((k, v) -> {
            Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(k)).contains(v);
        });
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPDfReportForData(Map<String, String> dataShouldPresent, Map<String, String> dataShouldNotPresent) {
        Selenide.sleep(5000);

        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));

        Selenide.sleep(2000);

        downloadButton = $x(".//button[@title='Download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(14000);

        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        dataShouldPresent.forEach((k, v) -> {
            Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(k)).contains(v);
        });

        dataShouldNotPresent.forEach((k, v) -> {
            Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(k)).doesNotContain(v);
        });

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportContainsDocuments(String tag, List<String> documentsName){
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        documentsName.forEach((v) -> {
            Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(tag)).contains(v);
        });
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportDoesntContainsDocuments(String tag) {
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(3000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(4000);
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        Assertions.assertThat(e2bregions.getR2KeyValueFromPdf(tag).size()).isEqualTo(0);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BPdfReportType(String value) {
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());

        $$("iframe").get(1).shouldBe(exist, Duration.ofSeconds(30));
        Selenide.switchTo().frame(frames.get(1));

        $$("iframe").get(0).shouldBe(exist, Duration.ofSeconds(30));
        Selenide.switchTo().frame(frames.get(0));

        System.out.println("About to click download button");
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible, Duration.ofSeconds(60)).click();
        Selenide.sleep(14000);
        if (value.contains("FU1")) {
            value = "FU(1)";
        }
        if (value.contains("FU2")) {
            value = "FU(2)";
        }
        E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        Assertions.assertThat(String.join(",", e2bregions.getallValueFromPdf())).contains("Report Type " + value);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyE2BR3ReportContainText(List<String> textToVerify) {
        Selenide.sleep(15000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.sleep(25000);
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(12000);
        File medwatchFile = FileUtils.getLastModifiedFileForReport();
        textToVerify.forEach(text -> Assertions.assertThat(new E2bregions(medwatchFile).getallValueFromPdf().get(0)
                .replaceAll("[\\r\\n]+", "")).contains(text.replaceAll("[\\r\\n]+", "")));
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyMedWatchReportContainText(List<String> textToVerify) {
        Selenide.sleep(10000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist,Duration.ofSeconds(30)));
        Selenide.sleep(10000);
        System.out.println("About to click download button");
        downloadButton = $$x(".//header[@class='bcpr-PreviewHeader']//button[@title='Download']").last();
        downloadButton.execute(jsClick());
        Selenide.sleep(10000);
        final E2bregions e2bregions = new E2bregions(FileUtils.getLastModifiedFileForReport());
        textToVerify.forEach(text ->  Assertions.assertThat(e2bregions.getallValueFromPdf().get(0)
                .replaceAll("[\\r\\n]+","").replaceAll(" ","")).contains(text.replaceAll("[\\r\\n]+","").replaceAll(" ","")));

        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame downloadReport() {
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));

        System.out.println("About to click download button");
        downloadButton= $$x(".//button[@title='Download']").last();
        downloadButton.execute(jsClick());

        Selenide.sleep(15000);
        Selenide.switchTo().defaultContent();

        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame downloadE2BDecodedViewerReport() {
        Selenide.sleep(5000);
        e2BViewer.click(ClickOptions.usingJavaScript());
        Selenide.switchTo().frame(frames.get(1).shouldBe(exist));
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);
        downloadButton = $x("//button[@class='bp-btn-plain bp-btn-download']");
        downloadButton.shouldBe(visible).click();
        Selenide.sleep(2000);
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }


    @Override
    public IReportPageBoxPreviewLayoutFrame verifyCIOMSReportContainText(List<String> textToVerify) {
        Selenide.sleep(5000);
        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));
        Selenide.sleep(2000);

        downloadButton = $x(".//div[contains(@class,'bcpr-PreviewHeader-controls')]//button[@title='Download']");
        downloadButton.execute(jsClick());
        Selenide.sleep(5000);
        File medwatchFile = FileUtils.getLastModifiedFileForReport();
        textToVerify.forEach(text -> Assertions.assertThat(new E2bregions(medwatchFile).getallValueFromPdf().get(0)
                .replaceAll("[\\r\\n]+", "")).contains(text.replaceAll("[\\r\\n]+", "")));
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().defaultContent();
        WaitUtils.waitForSpinnerToDisappear();;
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame verifyCIOMSReportContainTextNew(List<String> textToVerify) {
        Selenide.sleep(5000);

        Selenide.switchTo().frame(frames.get(0).shouldBe(exist));

        System.out.println("About to click download button");
        downloadButton= $$x(".//button[@title='Download']").last();
        downloadButton.execute(jsClick());

        Selenide.sleep(15000);
        File medwatchFile = FileUtils.getLastModifiedFileForReport();
        String medwatchText;
        if (DRIVER_TYPE.equals("REMOTE")) {
            medwatchText = String.join("[\\r\\n]+", new E2bregions(medwatchFile).getallValueFromPdf()).replaceAll("[\\r\\n]+", " ");

        } else {
            medwatchText = String.join("\r\n", new E2bregions(medwatchFile).getallValueFromPdf()).replaceAll("\r\n", " ");

        }
        System.out.println("Joined medwatch text: " + medwatchText);
        textToVerify.forEach(text -> Assertions.assertThat(String.join("\r\n", medwatchText.replaceAll(" ",""))).contains(text.replaceAll(" ","")));
        Selenide.switchTo().defaultContent();

        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }
}