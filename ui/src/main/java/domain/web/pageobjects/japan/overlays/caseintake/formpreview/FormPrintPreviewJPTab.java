package domain.web.pageobjects.japan.overlays.caseintake.formpreview;

import com.codeborne.selenide.*;
import domain.web.FeatureContext;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.SneakyThrows;
import lombok.extern.java.Log;
import data.models.caseintake.InboxComponentModel;
import data.dto.PrintDto;
import org.apache.commons.lang.StringUtils;
import utils.FileDownloader;
import utils.SeleniumUtils;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.apache.commons.lang3.StringUtils.left;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static utils.JavaScriptFunction.jsClick;

@Log
public class FormPrintPreviewJPTab implements IFormPrintPreviewTab {

    private final SelenideElement parent = $x("//div[contains(@class, 'FormPrintPreviewer')]"),
            boxPreviewAppFrame = parent.$x(".//iframe[contains(@id,'canvas-outer')]"),
            boxPreviewFrame = $x("//iframe[contains(@id,'canvas-inner')]"),
            downloadButton = $x(".//button[@title = 'Download' and @data-testid = 'download-preview']"),
            printButton = $x(".//button[@title = 'Print']"),
            alertPrintButton = $x("//div[@class='bp-popup-modal']//button[contains(text(),'Print')]"),
            closePrintFormBtn = $x("//span[text() = 'Form Print Preview']/../..//button[.//span[text() = 'Close Form Print Preview']]"),
            patientDetails = $x(".//span[text() = 'Patient > Patient Details']"),
            narrativeDetails = $x(".//span[text() = 'Narrative > Case Narrative']"),
            totalNumberOfRecordsSelected = $x(".//span[contains(text(),'選択されたレコードの合計')]/following-sibling::span[2]"),
            totalNumberOfRecordsPrinted = $x(".//span[contains(text(),'正常に印刷されたレコードの合計')]/following-sibling::span[2]"),
            totalNumberOfRecordsFailed = $x(".//span[contains(text(),'印刷に失敗したレコードの合計')]/following-sibling::span[2]"),
            summaryHeader = $x(".//span[contains(text(),'一括印刷のサマリー')]"),
            productDetails = $x(".//span[contains(text(), 'Drug > Product >')]"),
            parentDetails = $x(".//span[contains(text(),'Parent > Parent Details')]"),
            pageTimestamp = $x(".//span[contains(text(), '日付:')]");


    private ElementsCollection tabsHeader = $$("a.tabHeader"),
            reportPages = $$x("//div[@class = 'page']");


    @Override
    public IFormPrintPreviewTab verifyPrintFormPreviewDisplayed(boolean isCoded) {
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text("フォーム印刷プレビュー")).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        loadAllPages();
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyPrintBtn() {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        printButton.shouldBe(exist, Duration.ofSeconds(10)).execute(jsClick());
        Selenide.sleep(5000);
        if (alertPrintButton.exists()) {
            alertPrintButton.execute(jsClick());
            Selenide.sleep(5000);
        }
        switchTo().defaultContent();
        switchTo().defaultContent();
        sleep(5000);
        assertTrue(WebDriverRunner.driver().getWebDriver().getWindowHandles().size() == 3, "New window is not opened!");
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyPatientLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localPatientElement = patientDetails.$$x("./following-sibling::span[text() = '" + value + "']/preceding-sibling::span[2]").find(exactText(labelName));
        localPatientElement.shouldBe(exist, Duration.ofSeconds(30));
        localPatientElement.scrollIntoView(false);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyCaseNarrativeLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localNarrativeElement = narrativeDetails.shouldBe(exist, Duration.ofSeconds(30)).$$x("./following-sibling::span[text() = '" + value + "']/preceding-sibling::span[2]").find(exactText(labelName));
        localNarrativeElement.shouldBe(exist, Duration.ofSeconds(30));
        localNarrativeElement.scrollIntoView(false);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyProductSectionLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        if (value.length() > 20) {
            value = value.substring(0, 20);
        }
        SelenideElement localNarrativeElement = $$x("//span[contains(text(), '" + value + "')]/preceding-sibling::span[2]").find(exactText(labelName));
        localNarrativeElement.shouldBe(exist, Duration.ofSeconds(30));
        localNarrativeElement.scrollIntoView(false);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyBlindedProductSectionLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localNarrativeElement = $$x("//span[contains(text(), '" + left(value, 20) + "')]/preceding-sibling::span[2]").find(exactText(labelName));
        localNarrativeElement.shouldBe(exist, Duration.ofSeconds(30));
        localNarrativeElement.scrollIntoView(false);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyDownloadPDF() {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        downloadButton.shouldBe(exist, Duration.ofSeconds(15)).execute(jsClick());
        sleep(5000);
        FileDownloader fileDownloader=new FileDownloader();
        File pdfFile= fileDownloader.getLastModifiedFileForReport();
        if(FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES)==null){
            ArrayList<File> pdfAttachments = new ArrayList<>();
            pdfAttachments.add(pdfFile);
            FeatureContext.addObjectToContext(FeatureContext.Entity.PDF_FILES, pdfAttachments);
        }
        else {
            ArrayList<File> attachments=FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
            attachments.add(pdfFile);
        }
        Selenide.closeWindow();
        Selenide.switchTo().window(0);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    private boolean isFileDownloaded(String filename) {
        Selenide.executeJavaScript("window.open()");
        Selenide.switchTo().window(1).navigate().to("chrome://downloads");
        String file = (String) Selenide.executeJavaScript("return document.querySelector('downloads-manager').shadowRoot.querySelector('#downloadsList downloads-item').shadowRoot.querySelector('div#content #file-link').text");
        log.info("Name of the downloaded file = " + file);
        String downloadedPath = (String) Selenide.executeJavaScript("return document.querySelector('downloads-manager').shadowRoot.querySelector('#downloadsList downloads-item').shadowRoot.querySelector('div.is-active.focus-row-active #file-icon-wrapper img').src");
        log.info("Path to the downloaded file = " + downloadedPath);
        String updatedPath = StringUtils.substringBetween(downloadedPath, "chrome://fileicon/?path=", "&scale").replace("%2F", "/");
        log.info("Path to the updated file = " + updatedPath);
        assertTrue(file.contains(filename), "File has wrong name!");
        Selenide.closeWindow();
        Selenide.switchTo().window(0);
        return new File(updatedPath).exists();
    }

    @Override
    public void closePrintForm() {
        closePrintFormBtn.execute(jsClick());
    }

    private void loadAllPages() {
        reportPages.shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(60));
        int pageCount = reportPages.size();
        IntStream.range(0, pageCount).forEach(d -> {
            reportPages.get(d).scrollIntoView(true);
            Selenide.sleep(300);
        });
    }

    @Override
    public IFormPrintPreviewTab verifyBulkPrintPDFSummarySection(List<InboxComponentModel> intakeList, boolean isCoded) {
        String intake1 = intakeList.get(0).getIntakeItem();
        String intake2 = intakeList.get(1).getIntakeItem();
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text("Form Print Preview")).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SeleniumUtils.verifyElementExist(summaryHeader, true);
        assertEquals(Integer.parseInt(totalNumberOfRecordsSelected.getText()),
                Integer.parseInt(totalNumberOfRecordsPrinted.getText()) + Integer.parseInt(totalNumberOfRecordsFailed.getText()),
                "The total selected record that is sum of total printed and failed record is displayed correctly");
        assertEquals($$x("//*[text()='" + intake1 + "']").size(), 4, intake1 + " : Intake Present");
        assertEquals($$x("//*[text()='" + intake2 + "']").size(), 4, intake2 + " : Intake Present");
        loadAllPages();
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyBulkCasePrintPDFSummarySection() {
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text("Form Print Preview")).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).scrollIntoView(true);
        SeleniumUtils.verifyElementExist(summaryHeader, true);
        assertEquals(Integer.parseInt(totalNumberOfRecordsSelected.getText()),
                Integer.parseInt(totalNumberOfRecordsPrinted.getText()) + Integer.parseInt(totalNumberOfRecordsFailed.getText()),
                "The total selected record that is sum of total printed and failed record is displayed correctly");
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyIntakeNumberInBulkPDFPage(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        loadAllPages();
        SelenideElement localElement = $$x("*//span[text() = '" + labelName + "']/following-sibling::span[2]")
                .find(exactText(value));
        localElement.shouldBe(exist, Duration.ofSeconds(30));
        localElement.scrollIntoView(false);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @SneakyThrows
    @Override
    public IFormPrintPreviewTab verifyCaseNumberInBulkPDFPage(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localElement;
        boolean flag = false;
        for (SelenideElement page : reportPages) {
            page.scrollIntoView(true).shouldHave(visible, Duration.ofSeconds(1));
            localElement = $$x("*//span[text() = '" + labelName + "']/following-sibling::span[2]")
                    .find(exactText(value));
            flag = localElement.exists();
            if (flag) {
                localElement.parent().parent().scrollIntoView(true);
                Selenide.sleep(1000);
                SeleniumUtils.verifyElementDisplayed(localElement, true);
                break;
            }
        }
        assertTrue(flag, value + ": Case details not present in PDF Viewer.");
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyPatientLabelANdScrollToView(String labelName, String value, boolean isScrollToView) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localPatientElement = patientDetails.$$x("./following-sibling::span[text() = '" + value + "']/preceding-sibling::span[2]").find(exactText(labelName));
        localPatientElement.shouldBe(exist, Duration.ofSeconds(30));
        localPatientElement.scrollIntoView(isScrollToView);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyBulkPrintPDFTimestamp(LocalDateTime expectedDateTime) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).scrollIntoView(true);
        String rawDateString = pageTimestamp.shouldBe(visible, Duration.ofSeconds(30)).getText().replace("*", "").trim();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd H:mm", Locale.JAPAN);
        validatePDFTimestamp(expectedDateTime, rawDateString, formatter);

        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    private static void validatePDFTimestamp(LocalDateTime expectedDateTime, String rawDateString, DateTimeFormatter formatter) {
        String dateTimeString = "";
        try {
            String[] dateTokens = rawDateString.split(" ");
            dateTimeString = dateTokens[1] + " " + dateTokens[2];
        } catch (IndexOutOfBoundsException e) {
            throw new AssertionError("Cannot extract date from string '" + rawDateString + "'");
        }
        LocalDateTime pageDateTime = LocalDateTime.parse(dateTimeString, formatter);
        assertTrue(pageDateTime.isAfter(expectedDateTime.minusMinutes(2)) && pageDateTime.isBefore(expectedDateTime.plusMinutes(2)));
    }

    @Override
    public IFormPrintPreviewTab verifyPrintData(List<PrintDto> expectedData) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        switchTo().frame(boxPreviewFrame.shouldBe(visible, Duration.ofSeconds(60)));
        for (PrintDto tableRowData : expectedData) {
            scrollToSection(tableRowData.getSectionName());
            SelenideElement section = $x(String.format(".//span[text() = \"%s\"]", tableRowData.getSectionName()));
            SelenideElement element = section.$$x("./following-sibling::span[text() = '" + tableRowData.getElementData() + "']/preceding-sibling::span[2]").find(exactText(tableRowData.getElementName()));
            if (element.exists()) {
                element.shouldBe(exist, Duration.ofSeconds(30));
                element.scrollIntoView(true);
            } else if (!element.exists()) {
                element = section.$$x("./ancestor::div[@class='page']/following-sibling::div[1]/div[2]//following-sibling::span[text() = '" + tableRowData.getElementData() + "']/preceding-sibling::span[2]").find(exactText(tableRowData.getElementName()));
                element.shouldBe(exist, Duration.ofSeconds(30));
                element.scrollIntoView(true);
            }
        }
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    private void scrollToSection(String sectionName) {
        if (cellWithText(sectionName).isDisplayed()) {
            return;
        }
        for (SelenideElement page : $$x("//div[@data-page-number]")) {
            page.scrollIntoView("{behavior: \"smooth\", block: \"center\", inline: \"center\"}");
            Selenide.sleep(2000);
            if (cellWithText(sectionName).isDisplayed()) {
                cellWithText(sectionName).scrollIntoView(false);
                break;
            }
        }
    }

    private SelenideElement cellWithText(String text) {
        return $x(String.format("//span[contains(text(), \"%s\") and @role='presentation']", text));
    }
}
