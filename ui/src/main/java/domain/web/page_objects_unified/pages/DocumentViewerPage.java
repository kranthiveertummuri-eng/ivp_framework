package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.pageobjects.components.caseintake.IBoxPreviewerComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IiTriageOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.CLOSE;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.*;

public class DocumentViewerPage implements IDocumentViewerPage {
    SelenideElement parent = $$x(".//div[@class='oneWorkspaceTabWrapper']").findBy(Condition.visible);
    SelenideElement validityImg = parent.$x(".//flexipage-field-section2//flexipage-field[contains(@data-field-id,'IVPCINT_Document_Validity_cField')]//img");
    SelenideElement closeReductionButton = parent.$x(".//section[@role='dialog']//lightning-primitive-icon");
    SelenideElement openDVRButton = parent.$x(".//img[@alt='" + LocalizationUtils.translate("DVR Generated") + "']");
    SelenideElement e2bFileType = parent.$x(".//flexipage-field[contains(@data-field-id, 'IVPCINT_E2B_File_Type_cField')]//lightning-formatted-text");
    SelenideElement containsPIICheckBox = parent.$x(".//input[contains(@name, 'Contains_PII')]"),
    previewAccess = parent.$x(".//div[contains(@class, 'IVPCINTSdBoxWrapper')]//div[text()='"+UIStrings.PREVIEW_ACCESS_RESTRICTED+"']"),
    downloadButton = $x("//button[@title = 'Download']"),
    printButton = $x("//button[@title = 'Print']"),
    editButton = parent.$x(".//button[text()='" + Button.EDIT.getName() + "']"),
    saveButton = parent.$x(".//button[text()='" + Button.SAVE.getName() + "']"),
    containsPIICheckBoxOnEdit = parent.$x(".//div[contains(@class, 'slds-modal__content')]//input[contains(@name, 'Contains_PII')]"),
    addToAllOnEdit = parent.$x(".//div[contains(@class, 'slds-modal__content')]//input[contains(@name, 'Add_to_All')]"),
    addToAll = parent.$x(".//input[contains(@name, 'Add_to_All')]"),
    isRedacted = parent.$x(".//input[contains(@name, 'Is_Redacted')]"), actionRestrictedMessage = $x("//div[text()='" + UIStrings.ACTION_IS_RESTRICTED + "']"),
    close = $x("//div[contains(@class,'slds-modal__container ')]//button[@title='"+ CLOSE.getName() +"']");

    @Override
    public IDocumentViewerPage verifyDocumentValidity(boolean isValid) {
        String attribute = validityImg.shouldHave(Condition.visible).getAttribute("alt");
        if (isValid) {
            Assert.assertEquals(attribute, "Valid");
        }
        return UnifiedPageFactory.getDocumentViewerPage();
    }

    @Override
    public IBoxPreviewerComponent getDocumentPreviewerComponent() {
        return CaseIntakePageFactory.getBoxPreviewerComponent(parent);
    }

    @Override
    public IiTriageOverlay clickTriageAccept() {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndClickMenuItem(UIStrings.TRIAGE_ACCEPT);
        return UnifiedPageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay clickTriageReject() {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndClickMenuItem(UIStrings.TRIAGE_REJECT);
        return UnifiedPageFactory.getItriageOverlay();
    }

    @Override
    public IRedactFormPage clickRedact() {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndClickMenuItem(Button.REDACT.getName());
        return CaseIntakePageFactory.getWrappedRedactFormPage();
    }

    @Override
    public IDocumentViewerPage closeRedactOverlay() {
        closeReductionButton.shouldHave(Condition.enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getDocumentViewerPage();
    }

    @Override
    public IBoxPreviewerComponent openDVRReport() {
        openDVRButton.scrollIntoView(INLINE_CENTER).shouldHave(Condition.enabled, TimeUtils.TIMEOUT_XL).click();
        TimeUtils.waitABit();
        Selenide.switchTo().window(1);
        return CaseIntakePageFactory.getBoxPreviewerComponent(parent);
    }

    @Override
    public IRedactFormPage verifyRedactButton(boolean isDisplayed) {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndVerifyMenuItems(Button.REDACT.getName(), isDisplayed);
        return CaseIntakePageFactory.getWrappedRedactFormPage();
    }

    @Override
    public IDocumentViewerPage verifyMarkAsInvalidButton(boolean isDisplayed) {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndVerifyMenuItems(Button.MARK_AS_INVALID.getName(), isDisplayed);
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage clickMarkAsInvalid() {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndClickMenuItem(Button.MARK_AS_INVALID.getName());
        return UnifiedPageFactory.getDocumentViewerPage();
    }

    @Override
    public IDocumentViewerPage verifyReprocessButton(boolean isDisplayed) {
        UnifiedPageFactory.getWrappedGlobalHeader().openMultifunctionalMenuAndVerifyMenuItems(Button.REPROCESS.getName(), isDisplayed);
        return UnifiedPageFactory.getDocumentViewerPage();
    }

    @Override
    public IDocumentViewerPage verifyE2BFileType(String fileType) {
        e2bFileType.scrollIntoView(false).shouldHave(Condition.exactText(fileType).because("Wrong E2B File Type"), TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyContainsPIICheckbox(boolean isChecked) {
        containsPIICheckBox.shouldBe(isChecked ? selected : not(selected));
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyAddToAllCheckbox(boolean isChecked) {
        addToAll.shouldBe(isChecked ? selected : not(selected));
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyIsRedactedCheckbox(boolean isChecked) {
        isRedacted.shouldBe(isChecked ? selected : not(selected));
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyContainsPIICheckboxOnEdit(boolean isEnabled, boolean isChecked) {
        containsPIICheckBoxOnEdit.shouldBe(isEnabled ? enabled : not(enabled)).shouldBe(isChecked ? selected : not(selected));
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyAddToAllCheckboxOnEdit(boolean isEnabled, boolean isChecked) {
        addToAllOnEdit.shouldBe(isEnabled ? enabled : not(enabled)).shouldBe(isChecked ? selected : not(selected));
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyDownloadButton(boolean isDisplayed) {
        if(isDisplayed){
            Selenide.switchTo().frame($x(".//iframe"));
        }
        verifyElementDisplayed(downloadButton, isDisplayed);
        if(isDisplayed){
            switchTo().defaultContent();
        }
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyPrintButton(boolean isDisplayed) {
        if(isDisplayed){
            Selenide.switchTo().frame($x(".//iframe"));
        }
        verifyElementDisplayed(printButton, isDisplayed);
        if(isDisplayed){
            switchTo().defaultContent();
        }
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyEditButton(boolean isDisplayed) {
        verifyElementDisplayed(editButton, isDisplayed);
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage clickOnEditButton() {
        editButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage clickOnSaveButton() {
        saveButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage clickOnAddToAllButton() {
        addToAllOnEdit.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage clickOnContainsButton() {
        containsPIICheckBoxOnEdit.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IInboxItemRecordPage clickOnCloseButton() {
        close.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public IDocumentViewerPage verifyPreviewAccessRestricted(boolean isDisplayed) {
        verifyElementDisplayed(previewAccess, isDisplayed);
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyActionRestrictedMessage() {
        actionRestrictedMessage.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getDocumentViewerPage();
    }
    @Override
    public IDocumentViewerPage verifyFields(List<String> fieldList) {
        ElementsCollection tableColumns=$$x(".//flexipage-field//div//dt//span");
        fieldList.forEach(column -> tableColumns.findBy(exactText(column)).scrollIntoView(INLINE_CENTER).shouldBe(visible));
        return UnifiedPageFactory.getDocumentViewerPage();
    }
}
