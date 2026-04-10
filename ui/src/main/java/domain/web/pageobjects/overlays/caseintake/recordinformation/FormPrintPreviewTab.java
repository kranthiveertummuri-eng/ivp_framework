package domain.web.pageobjects.overlays.caseintake.recordinformation;

import com.codeborne.selenide.*;
import data.enums.InterfaceLanguage;
import domain.web.FeatureContext;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.SneakyThrows;
import lombok.extern.java.Log;
import data.models.caseintake.InboxComponentModel;
import data.dto.PrintDto;
import org.apache.commons.lang.StringUtils;
import utils.FileDownloader;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TestContext;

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
public class FormPrintPreviewTab implements IFormPrintPreviewTab {

    private final SelenideElement parent = $x("//div[contains(@class, 'FormPrintPreviewer')]"),
            boxPreviewAppFrame = parent.$x(".//iframe"),
            downloadButton = $x(".//button[@title = 'Download']"),
            printButton = $x(".//button[@title = 'Print']"),
            alertPrintButton = $x("//div[@class='bp-popup-modal']//button[contains(text(),'Print')]"),
            closePrintFormBtn = $x("//span[text() = '" + LocalizationUtils.translate("Form Print Preview") + "']/../..//button[.//span[text() = '" + LocalizationUtils.translate("Close Form Print Preview") + "']]"),
            lastReportPage = $$x("//div[@class = 'page']").last(),
            patientDetails = $x(".//span[text() = '" + LocalizationUtils.translate("Patient > Patient Details") + "']"),
            narrativeDetails = $x(".//span[text() = 'Narrative and Case Comments > Case Narrative']"),
            totalNumberOfRecordsSelected = $x(".//span[contains(text(),'" + LocalizationUtils.translate("Total No. of Records Selected") + "')]/following-sibling::span[1]"),
            totalNumberOfRecordsPrinted = $x(".//span[contains(text(),'" + LocalizationUtils.translate("Total No. of Records Successfully Printed") + "')]/following-sibling::span[1]"),
            totalNumberOfRecordsFailed = $x(".//span[contains(text(),'" + LocalizationUtils.translate("Total No. of Records Failed to Print") + "')]/following-sibling::span[1]"),
            summaryHeader = $x(".//span[contains(text(),'" + LocalizationUtils.translate("Summary of Bulk Print") + "')]"),
            productDetails = $x(".//span[contains(text(), 'Drug > Product >')]"),
            parentDetails = $x(".//span[contains(text(),'Parent > Parent Details')]"),
            pageTimestamp = $x(".//span[contains(text(),'" + LocalizationUtils.translate("Date:") + "')]");


    private ElementsCollection tabsHeader = $$("a.tabHeader"),
            reportPages = $$x("//div[@class = 'page']");


    @Override
    public IFormPrintPreviewTab verifyPrintFormPreviewDisplayed(boolean isCoded) {
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text(LocalizationUtils.translate("Form Print Preview"))).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        loadAllPages();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyPrintBtn() {
        int oldSize = WebDriverRunner.driver().getWebDriver().getWindowHandles().size();
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        printButton.shouldBe(exist, Duration.ofSeconds(10)).execute(jsClick());
        Selenide.sleep(5000);
        if (alertPrintButton.exists()) {
            alertPrintButton.execute(jsClick());
            Selenide.sleep(5000);
        }
        switchTo().defaultContent();
        sleep(5000);
        assertTrue(WebDriverRunner.driver().getWebDriver().getWindowHandles().size() > oldSize, "New window is not opened!");
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyPatientLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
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
        SelenideElement localNarrativeElement = narrativeDetails.shouldBe(exist, Duration.ofSeconds(30)).$$x("./following-sibling::span[text() = '" + value + "']/preceding-sibling::span[1]").find(exactText(labelName));
        localNarrativeElement.shouldBe(exist, Duration.ofSeconds(30));
        localNarrativeElement.scrollIntoView(false);
        switchTo().defaultContent();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyProductSectionLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        if (value.length() > 20) {
            value = value.substring(0, 20);
        }
        SelenideElement localNarrativeElement = $$x("//span[contains(text(), '" + value + "')]/preceding-sibling::span[2]").find(exactText(labelName));
        localNarrativeElement.shouldBe(exist, Duration.ofSeconds(30));
        localNarrativeElement.scrollIntoView(false);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyBlindedProductSectionLabel(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localNarrativeElement = $$x("//span[contains(text(), '" + left(value, 20) + "')]/preceding-sibling::span[2]").find(exactText(labelName));
        localNarrativeElement.shouldBe(exist, Duration.ofSeconds(30));
        localNarrativeElement.scrollIntoView(false);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyDownloadPDF() {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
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
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text(LocalizationUtils.translate("Form Print Preview"))).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SeleniumUtils.verifyElementExist(summaryHeader, true);
        assertEquals(Integer.parseInt(totalNumberOfRecordsSelected.getText()),
                Integer.parseInt(totalNumberOfRecordsPrinted.getText()) + Integer.parseInt(totalNumberOfRecordsFailed.getText()),
                "The total selected record that is sum of total printed and failed record is displayed correctly");
        assertTrue($$x("//*[text()='" + intake1 + "']").first().exists() , intake1 + " not present");
        assertTrue($$x("//*[text()='" + intake2 + "']").first().exists(), intake2 + " not present");
        loadAllPages();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyBulkCasePrintPDFSummarySection() {
        tabsHeader.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(text("Form Print Preview")).shouldBe(visible, Duration.ofSeconds(90));
        parent.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).scrollIntoView(true);
        SeleniumUtils.verifyElementExist(summaryHeader, true);
        assertEquals(Integer.parseInt(totalNumberOfRecordsSelected.getText()),
                Integer.parseInt(totalNumberOfRecordsPrinted.getText()) + Integer.parseInt(totalNumberOfRecordsFailed.getText()),
                "The total selected record that is sum of total printed and failed record is displayed correctly");
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyIntakeNumberInBulkPDFPage(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        loadAllPages();
        SelenideElement localElement = $$x("*//span[text() = '" + labelName + "']/following-sibling::span[1]")
                .find(exactText(value));
        localElement.shouldBe(exist, Duration.ofSeconds(30));
        localElement.scrollIntoView(false);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @SneakyThrows
    @Override
    public IFormPrintPreviewTab verifyCaseNumberInBulkPDFPage(String labelName, String value) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localElement;
        boolean flag = false;
        for (SelenideElement page : reportPages) {
            page.scrollIntoView(true).shouldHave(visible, Duration.ofSeconds(1));
            localElement = $x("*//span[text() = '" + value + "']");
            flag = localElement.exists();
            if (flag) {
                localElement.scrollIntoView(true);
                Selenide.sleep(1000);
                SeleniumUtils.verifyElementDisplayed(localElement, true);
                break;
            }
        }
        assertTrue(flag, value + ": Case details not present in PDF Viewer.");
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyPatientLabelANdScrollToView(String labelName, String value, boolean isScrollToView) {
        if (TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE) {
            WebDriverRunner.getWebDriver().switchTo().defaultContent();
        }
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        SelenideElement localPatientElement = patientDetails.$$x("./following-sibling::span[text() = '" + value + "']/preceding-sibling::span[1]").find(exactText(labelName));
        localPatientElement.shouldBe(exist, Duration.ofSeconds(30));
        localPatientElement.scrollIntoView(isScrollToView);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public IFormPrintPreviewTab verifyBulkPrintPDFTimestamp(LocalDateTime expectedDateTime) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        reportPages.get(0).scrollIntoView(true);
        String rawDateString = pageTimestamp.shouldBe(visible, Duration.ofSeconds(30)).getText();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a", Locale.US);
        validatePDFTimestamp(expectedDateTime, rawDateString, formatter);
        switchTo().defaultContent();

        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    private static void validatePDFTimestamp(LocalDateTime expectedDateTime, String rawDateString, DateTimeFormatter formatter) {
        String dateTimeString = "";
        try {
            String[] dateTokens = rawDateString.split(" ");
            dateTimeString = dateTokens[1] + " " + dateTokens[2] + " " + dateTokens[3];
        } catch (IndexOutOfBoundsException e) {
            throw new AssertionError("Cannot extract date from string '" + rawDateString + "'");
        }
        LocalDateTime pageDateTime = LocalDateTime.parse(dateTimeString, formatter);
        assertTrue(pageDateTime.isAfter(expectedDateTime.minusMinutes(2)) && pageDateTime.isBefore(expectedDateTime.plusMinutes(2)));
    }
    @Override
    public IFormPrintPreviewTab verifyPrintData(List<PrintDto> expectedData) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        for (PrintDto tableRowData : expectedData) {
            scrollToSection(tableRowData.getSectionName());
            SelenideElement section = $x(String.format(".//span[text() = \"%s\"]", tableRowData.getSectionName()));
            if(tableRowData.getElementName().contains("\n")){
                String[] nameParts = tableRowData.getElementName().split("\n");
                SelenideElement element = section.$$x("./following-sibling::span[text() = '" + tableRowData.getElementData() + "']/preceding-sibling::span[1]").find(exactText(nameParts[1])).$$x("./preceding-sibling::span[1]").find(exactText(nameParts[0]));
                if(element.exists()){
                    element.shouldBe(exist, Duration.ofSeconds(30));
                    element.scrollIntoView(true);
                }
            }else {
                SelenideElement element = section.$$x("./following-sibling::span[text() = '" + tableRowData.getElementData() + "']/preceding-sibling::span[1]").find(exactText(tableRowData.getElementName()));
                if (element.exists()) {
                    element.shouldBe(exist, Duration.ofSeconds(30));
                    element.scrollIntoView(true);
                } else if (!element.exists()) {
                    element = section.$$x("./ancestor::div[@class='page']/following-sibling::div//following-sibling::span[text() = '" + tableRowData.getElementData() + "']/preceding-sibling::span[1]").find(exactText(tableRowData.getElementName()));
                    if (!element.exists()) {
                        element = section.$x("./following-sibling::span[text() ='" + tableRowData.getElementName() + "']/following-sibling::span[text() = '" + tableRowData.getElementData() + "']");
                    }
                    element.shouldBe(exist, Duration.ofSeconds(30));
                    element.scrollIntoView(true);
                }
            }
        }
        switchTo().defaultContent();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }
    private void scrollToSection(String sectionName) {
        int currentPage = 1;
        while ($("div[data-page-number='" + currentPage + "']").exists() && cellsWithText(sectionName).size() == 0) {
            $("div[data-page-number='" + currentPage + "']").scrollIntoView("{behavior: \"smooth\", block: \"center\", inline: \"center\"}");
            Selenide.sleep(1000);
            currentPage++;
        }
    }
    private ElementsCollection cellsWithText(String text) {
        return $$x(String.format("//div/div[@class='textLayer']//span[text()=\"%s\"]", text));
    }
}
