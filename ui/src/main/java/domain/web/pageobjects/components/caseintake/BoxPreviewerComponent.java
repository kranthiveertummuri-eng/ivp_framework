package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.*;
import data.enums.caseintake.Button;
import domain.web.FeatureContext;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.tuple.Triple;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import repository.e2b.TableRowData;
import utils.FileDownloader;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.SeleniumUtils;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.*;

public class BoxPreviewerComponent implements IBoxPreviewerComponent {
    private final SelenideElement parent, boxPreviewerParent, generateBtn, generatingNotificationMessage,
            errorNotificationOverlay, closeNotificationBtn, boxPreviewerHeaderMessage,
            downloadButton, openInNewWindowBtn, reportPreviewerParent;

    public BoxPreviewerComponent(SelenideElement parent) {
        this.parent = parent;
        this.boxPreviewerParent = $x(".//div[contains(@class,'bp-container')]");
        this.reportPreviewerParent = parent.$x(".//div[contains(@class,'IVPCINTACKStatus')]/section");
        this.generateBtn = parent.$x(".//button[text() = 'Generate']");
        this.generatingNotificationMessage = parent.$x(".//h1[text() = 'E2B Preview generation has been Initiated.' or text() = 'E2B Preview generation is In Progress.']");
        this.errorNotificationOverlay = $$("h2").find(exactText("Notification")).closest(".slds-modal__container");
        this.closeNotificationBtn = errorNotificationOverlay.$x(".//button[@title = 'Close']");
        this.downloadButton = $x("//button[@data-testid='download-preview'] | //button[@title='Download']");
        this.boxPreviewerHeaderMessage = parent.$x(".//h1[text()]");
        this.openInNewWindowBtn = parent.$x(".//button[text() = 'Open In New Window']");
    }

    private SelenideElement cellWithText(String text) {
        return $x(String.format("//span[text()= \"%s\"]", text));
    }

    @Override
    public IBoxPreviewerComponent verifyOpenInNewWindowButtonEnabled(boolean isEnabled) {
        verifyElementEnabled(getButtonByName(boxPreviewerParent, Button.OPEN_IN_NEW_WINDOW), isEnabled);
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyBoxPreviewerComponentDisplayed(boolean isDisplayed) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        verifyElementDisplayed(boxPreviewerParent, isDisplayed);
        switchTo().defaultContent();
        return this;
    }

    @Override
    public String getBoxPreviewerHeaderMessage() {
        if (boxPreviewerHeaderMessage.exists()) {
            return boxPreviewerHeaderMessage.getText();
        } else {
            return "";
        }
    }

    @Override
    public IBoxPreviewerComponent clickGenerateBtn() {
        generateBtn.shouldBe(Condition.enabled).execute(jsClick());
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyGeneratingMessage() {
        generatingNotificationMessage.shouldBe(Condition.exist, Duration.ofSeconds(60));
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyBoxDisplayText(String text) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        if (text.contains("\n")) {
            List<String> split = List.of(text.split("\n"));
            split.forEach(el -> $x(String.format("//span[contains(text(), '%s')]", el)).shouldBe(enabled, Duration.ofSeconds(30)));
        } else {
            $x(String.format("//span[contains(text(), '%s')]", text)).shouldBe(enabled, Duration.ofSeconds(30));
        }
        switchTo().defaultContent();
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyE2BData(Map<String, String> expectedElementData) {
        Selenide.sleep(15000);
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        for (Map.Entry<String, String> entry : expectedElementData.entrySet()) {
            scrollDownTheDocumentUntilElementIsPresent(entry.getKey());
            ElementsCollection foundCells = cellsWithText(entry.getKey());
            boolean elementWasFound = false;
            for (SelenideElement cell : foundCells) {
                cell.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView("{behavior: \"instant\", block: \"center\", inline: \"center\"}");
                if (!entry.getValue().equals("#")) {
                    String columnText = cell.$$x("following-sibling::span").stream()
                            .limit(15)
                            .map(SelenideElement::getText)
                            .map(String::trim)
                            .filter(text -> !text.isBlank())
                            .collect(Collectors.joining(" "));
                    if (columnText.replaceAll(" ", "").contains(entry.getValue().replaceAll(" ", ""))) {
                        elementWasFound = true;
                        break;
                    }
                } else {
                    elementWasFound = !(cell.sibling(0).getText().isEmpty());
                }
            }
            Assert.assertTrue(elementWasFound, entry.getKey() + " - " + entry.getValue() + " was not found");
        }
        switchTo().defaultContent();
        return this;
    }

    public IBoxPreviewerComponent verifyE2BAllData(List<String> expectedElementData) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        for (String entry : expectedElementData) {
            scrollDownTheDocumentUntilElementIsPresent(entry);
            ElementsCollection foundCells = cellsWithText(entry);
            boolean elementWasFound = false;
            for (SelenideElement cell : foundCells) {
                cell.shouldBe(visible, Duration.ofSeconds(30));
                if (cell.isDisplayed()) {
                    elementWasFound = true;
                }
            }
            Assert.assertTrue(elementWasFound, entry + " was not found");
        }
        switchTo().defaultContent();
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyE2BDataAll(List<Triple<String, String, String>> expectedElementData) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        for (Triple<String, String, String> entry : expectedElementData) {
            scrollDownTheDocumentUntilElementIsPresent(entry.getMiddle());
            ElementsCollection foundCells = cellsWithText(entry.getMiddle());
            boolean elementWasFound = false;
            for (SelenideElement cell : foundCells) {
                cell.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView("{behavior: \"instant\", block: \"center\", inline: \"center\"}");
                if (!entry.getRight().equals("#")) {
                    String fieldValue = new ArrayList<>(cell.$$x("following-sibling::span"))
                            .stream()
                            .limit(10)
                            .map(SelenideElement::getText)
                            .map(String::trim)
                            .filter(text -> !text.isBlank())
                            .collect(Collectors.joining(" "));
                    String fieldName = cell.preceding(1).getText();
                    if (fieldValue.contains(entry.getRight()) && fieldName.contains(entry.getLeft())) {
                        elementWasFound = true;
                        break;
                    }
                } else {
                    Pattern pattern = Pattern.compile(".+[.].+[.].+");
                    Matcher matcher = pattern.matcher(entry.getMiddle());
                    if (matcher.find()) {
                        elementWasFound = (!(cell.sibling(1).getText().isEmpty())) && cell.preceding(1).getText().equals(entry.getLeft());
                    } else {
                        elementWasFound = !(cell.sibling(2).getText().isEmpty());
                    }
                }
            }
            Assert.assertTrue(elementWasFound, entry.getMiddle() + " - " + entry.getRight() + " was not found");
        }
        switchTo().defaultContent();
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyE2BData(List<TableRowData> expectedRowData) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        JavaScriptFunction.waitForHTML();
        $x("//span[contains(text(), 'Report') or contains(text(),'ファイルタイプ')]").shouldBe(visible, Duration.ofSeconds(120));
        List<String> missingData = new ArrayList<>();
        boolean addDataFlag = false;
        for (TableRowData tableRowData : expectedRowData) {
            scrollToSection(tableRowData.getSectionName());
            SelenideElement section = $x(String.format("//span[text() = '%s']", LocalizationUtils.translate(tableRowData.getSectionName())));
            SelenideElement elementName;
            if (tableRowData.getElementName().contains("\n")) {
                String[] elementNameParts = tableRowData.getElementName().split("\n");
                elementName = section.$x(String.format(".//following::span[starts-with(normalize-space(), \"%s\")]//following-sibling::span[contains(text(), \"%s\")]", elementNameParts[0].trim(), elementNameParts[1].trim()));
            } else {
                elementName = section.$x(String.format(".//following::span[text()=\"%s\"]", tableRowData.getElementName()));
                if (!elementName.exists()) {
                    elementName = section.$x(String.format(".//ancestor::div[@class='page']//following-sibling::div[@class='page']//div[2]//span[text()=\"%s\"]", tableRowData.getElementName()));
                }
            }
            elementName.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView("{behavior: \"smooth\", block: \"center\", inline: \"center\"}");
            ElementsCollection number = elementName.$$x(String.format(".//following-sibling::span[contains(text(), \"%s\")]//following-sibling::span[position() <= 2][text() and text()!=' ']", tableRowData.getElementNumber()));
            for (SelenideElement elementData : number) {
                if (elementData.getText().contains(tableRowData.getElementData().trim())) {
                    addDataFlag = true;
                }
            }
            if (!addDataFlag) {
                missingData.add(tableRowData.toString());
                addDataFlag = false;
            }
        }
        Assert.assertTrue(missingData.isEmpty(), "There are missing data in the table: " + missingData);
        switchTo().defaultContent();
        return this;
    }

    private void scrollToSection(String sectionName) {
//        if (cellWithText(sectionName).isDisplayed()) {
//            return;
//        }
        for (SelenideElement page : $$x("//div[@data-page-number]")) {
            page.scrollIntoView("{behavior: \"smooth\", block: \"center\", inline: \"center\"}");
            Selenide.sleep(2000);
            if (cellWithText(sectionName).isDisplayed()) {
                cellWithText(sectionName).scrollIntoView(false);
                break;
            }
        }
    }

    private ElementsCollection cellsWithText(String text) {
        return $$x(String.format("//span[contains(text(), '%s')]", text));
    }

    @Override
    public IBoxPreviewerComponent verifyNotificationMessage(String message) {
        errorNotificationOverlay.$("div.slds-modal__content").shouldHave(text(message));
        return CaseIntakePageFactory.getWrappedBoxPreviewerComponent(parent);
    }

    @Override
    public IBoxPreviewerComponent closeNotificationPopUp() {
        closeNotificationBtn.execute(jsClick());
        return this;
    }

    @Override
    public File
    downloadPDF() {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        downloadButton.scrollIntoView(false).shouldBe(exist, Duration.ofSeconds(20)).click();
        Selenide.sleep(10000);
        FileDownloader download = new FileDownloader();
        File pdfFile = download.getLastModifiedFileForReport();
        if (FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES) == null) {
            ArrayList<File> pdfAttachments = new ArrayList<>();
            pdfAttachments.add(pdfFile);
            FeatureContext.addObjectToContext(FeatureContext.Entity.PDF_FILES, pdfAttachments);
        } else {
            ArrayList<File> attachments = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
            attachments.add(pdfFile);
        }
        switchTo().defaultContent();
        return pdfFile;
    }

    @Override
    public IBoxPreviewerComponent verifyDVRReportData(Map<String, String> expectedElementData, boolean isDataPresent, boolean isCloseReport) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        $x("//span[contains(text(), 'Data Validation Error and Warning messages')]").shouldBe(visible, Duration.ofSeconds(80));
            for (Map.Entry<String, String> entry : expectedElementData.entrySet()) {
                if (isDataPresent) {
                    scrollDownTheDocumentUntilElementIsPresent(entry.getKey());
                    ElementsCollection foundCells = cellsWithText(entry.getKey());
                    boolean elementWasFound = false;
                    for (SelenideElement cell : foundCells) {
                        cell.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView("{behavior: \"instant\", block: \"center\", inline: \"center\"}");
                        String columnText = cell.$$x("following-sibling::span").stream()
                                .limit(10)
                                .map(SelenideElement::getText)
                                .map(String::trim)
                                .filter(text -> !text.isBlank())
                                .collect(Collectors.joining(" "))
                                .trim()
                                .replace(" ", "");
                        if (columnText.contains(entry.getValue().trim().replace(" ", ""))) {
                            elementWasFound = true;
                            break;
                        }
                    }
                    Assert.assertTrue(elementWasFound, entry.getKey() + " - " + entry.getValue() + " was not found");
                }
                else{
                    ElementsCollection foundCells = cellsWithText(entry.getKey());
                    Assert.assertTrue(foundCells.size()==0, entry.getKey() + " was found");
                }
            }
        switchTo().defaultContent();
        if (isCloseReport) {
            downloadPDF();
            WebDriver driver = WebDriverRunner.getWebDriver();
            driver.close();
            Selenide.switchTo().window(0);
        }
        return this;
    }

    public IBoxPreviewerComponent verifyDVRReportDataWithSeverity(Map<String, String> expectedElementData, boolean isDataPresent, boolean isCloseReport, String severity) {
        Selenide.switchTo().frame(Selenide.$x(".//iframe"));
        $x("//span[contains(text(), 'Data Validation Error and Warning messages')]").shouldBe(visible, Duration.ofSeconds(80));
        for (Map.Entry<String, String> entry : expectedElementData.entrySet()) {
            if (isDataPresent) {
                scrollDownTheDocumentUntilElementIsPresent(entry.getKey());
                ElementsCollection foundCells = cellsWithText(entry.getKey());
                boolean elementWasFound = false;
                for (SelenideElement cell : foundCells) {
                    cell.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView("{behavior: \"instant\", block: \"center\", inline: \"center\"}");
                    String columnText = cell.$$x("following-sibling::span").stream()
                            .limit(10)
                            .map(SelenideElement::getText)
                            .map(String::trim)
                            .filter(text -> !text.isBlank())
                            .collect(Collectors.joining(" "))
                            .trim()
                            .replace(" ", "");
                    if (columnText.contains(entry.getValue().trim().replace(" ", ""))) {
                        elementWasFound = true;
                        $x("//span[text()='"+entry.getKey()+"']/preceding-sibling::span[contains(text(),'"+severity+"')]").shouldBe(visible);
                        break;
                    }
                }
                Assert.assertTrue(elementWasFound, entry.getKey() + " - " + entry.getValue() + " was not found");
                Selenide.sleep(3000);
            }
            else{
                ElementsCollection foundCells = cellsWithText(entry.getKey());
                Assert.assertTrue(foundCells.size()==0, entry.getKey() + " was found");
            }
        }
        switchTo().defaultContent();
        if (isCloseReport) {
            downloadPDF();
            Selenide.closeWindow();
            Selenide.switchTo().window(0);
        }
        return this;
    }

    @Override
    public IBoxPreviewerComponent verifyClickOnNewWindowBtn(boolean isDisplayed) {
        verifyElementDisplayed(openInNewWindowBtn, isDisplayed);
        return this;
    }

    private void scrollDownTheDocumentUntilElementIsPresent(String element) {
        int currentPage = 1;
        while ($("div[data-page-number='" + currentPage + "']").exists() && cellsWithText(element).size() == 0) {
            $("div[data-page-number='" + currentPage + "']").scrollIntoView(false);
            Selenide.sleep(1000);
            currentPage++;
        }
    }

}
