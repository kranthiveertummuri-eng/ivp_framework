package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;
import utils.WaitUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class SelectSourceDocumentOverlay implements ISelectSourceDocumentOverlay {
    private final SelenideElement parent = Selenide.$x("//div[@class='slds-modal__container']");
    private final SelenideElement sendForProcessingButton = parent.$x(".//button[text()='" + LocalizationUtils.translate(UIStrings.SEND_FOR_PROCESSING) + "']");
    private final By translateButton = By.xpath(".//lightning-primitive-cell-factory[@data-label='Translate?']//button");
    private final By translateCheckbox = By.xpath(".//lightning-input//span[text()='Translate?']");
    private final By checkbox = By.xpath(".//label");
    private final SelenideElement applyButton = parent.$x(".//button[text()='"+ UIStrings.APPLY +"']");
    private final String rowFormat = ".//tr[.//th[contains(@data-col-key-value,'File_Name') and .//lightning-base-formatted-text='%s']]";
    private final SelenideElement noDocumentAvailableForProcessing = parent.$x(".//div/p[text()='"+UIStrings.NO_DOCUMENT_AVAILABLE_FOR_PROCESSING +"']");
    private final SelenideElement cancelButton = parent.$x(".//button[text()='"+ Button.CANCEL.getName() +"']");
    private final ElementsCollection tableRows = parent.$$x(".//table/tbody/tr");

    @Override
    public ISelectSourceDocumentOverlay selectFile(String name) {
        parent.$(By.xpath(String.format(rowFormat, name))).$(checkbox).click();
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }

    @Override
    public ISelectSourceDocumentOverlay verifyNoDocumentAvailableForProcessing() {
        noDocumentAvailableForProcessing.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }

    @Override
    public ISelectSourceDocumentOverlay selectFileForTranslation(String name) {
        parent.$(By.xpath(String.format(rowFormat, name))).$(translateButton).click();
        parent.$(translateCheckbox).shouldHave(Condition.enabled, TimeUtils.TIMEOUT_M).click();
        if (applyButton.exists()){
            applyButton.click();
        }
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }

    @Override
    public IInboxItemRecordPage clickSendForProcessing() {
        sendForProcessingButton.shouldHave(Condition.enabled, TimeUtils.TIMEOUT_L).click();
        WaitUtils.waitForSpinnerToDisappear();
        return UnifiedPageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public ISelectSourceDocumentOverlay verifyTableColumns(List<String> columnList) {
        ElementsCollection tableColumns=$$x(".//span[text()='Source Document']//ancestor::lst-related-list-view-manager//table/thead/tr/th//span[2]");
        Assert.assertEquals(tableColumns.size(), columnList.size() , "Incorrect columns is displayed");
        columnList.forEach(column -> tableColumns.findBy(exactText(column)).shouldBe(visible));
        SeleniumUtils.createScreenshot("Verify Table columns");
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }
    @Override
    public ISelectSourceDocumentOverlay verifySelectSDTableColumns(List<String> columnList) {
        ElementsCollection tableColumns=$$x(".//h1[text()='Select Source Documents']//ancestor::div[@class='slds-modal__container']//table/thead/tr/th//span[2]");
        Assert.assertEquals(tableColumns.size(), columnList.size()+1 , "Incorrect columns is displayed");
        columnList.forEach(column -> tableColumns.findBy(exactText(column)).shouldBe(visible));
        SeleniumUtils.createScreenshot("Verify Table columns");
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }
    @Override
    public IInboxItemRecordPage clickCancelButton() {
        cancelButton.shouldHave(Condition.enabled, TimeUtils.TIMEOUT_L).click();
        return UnifiedPageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public ISelectSourceDocumentOverlay verifyTableRowsCount(int rows) {
        Assert.assertEquals(tableRows.size(), rows);
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }
    @Override
    public ISelectSourceDocumentOverlay verifyIsFilePresent(String fileName, boolean isPresent) {
        SelenideElement file = parent.$x(".//table/tbody/tr/th//div[.//text()='"+ fileName +"']");
        verifyElementDisplayed(file, isPresent);
        return UnifiedPageFactory.getSelectSourceDocumentOverlay();
    }
}
