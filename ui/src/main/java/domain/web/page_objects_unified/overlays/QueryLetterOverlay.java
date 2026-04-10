package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.AppUser;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import data.models.caseintake.QueryLetterComponentModel;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.*;

import java.io.File;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static data.constans.UIStrings.*;
import static utils.JavaScriptFunction.jsClick;

public class QueryLetterOverlay implements IQueryLetterOverlay {
    private SelenideElement parent = $x("(//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')])[last()]");
    private SelenideElement mailBody = parent.$x(".//div[contains(@class, 'slds-rich-text-area__content')]");
    private SelenideElement toDropDownField = parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + UIStrings.TO_COLON + "']//button[contains(@class,'slds-combobox__input')]");
    private SelenideElement fromSelectedValue = parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + UIStrings.FROM_COLON + "']//button//span");
    private SelenideElement theTotalAttachmentsSizeExceedTheLimitOf25MbPopUp = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (contains(text(), '" + LocalizationUtils.translate(UIStrings.THE_TOTAL_ATTACHMENT_SIZE_EXCEEDS_THE_LIMIT_OF_25_MB) + "'))]");
    private SelenideElement systemDoesntSupportUploadedFileFormatPopUp = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (contains(text(), \"" + LocalizationUtils.translate(UIStrings.SYSTEM_DOESNT_SUPPORT_UPLOADED_FILE_FORMAT) + "\"))]");
    private ElementsCollection attachmentsFileNames = parent.$$x(".//table[contains(@aria-describedby,'attachments')]//tbody//td[1]");
    private OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
    private SelenideElement getAttachmentPreviewButton(String attachmentFileName) {
        return parent.$x(".//table[contains(@aria-describedby,'attachments')]//tbody//tr[contains(.//text(), '" + attachmentFileName + "')]//*[@title='Preview']");
    }

    private SelenideElement getInput(String label) {
        return parent.$x(".//lightning-layout-item[.//label/text()='" + label + "']//input");
    }

    private SelenideElement getToDropDownOption(String toEmail) {
        return parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + UIStrings.TO_COLON + "']//lightning-base-combobox-item//span[text()=\"" + toEmail + "\"]");
    }
    private SelenideElement getFromDropDownOption(String toEmail) {
        return parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + UIStrings.FROM_COLON + "']//lightning-base-combobox-item//span[text()=\"" + toEmail + "\"]");
    }

    private SelenideElement getLightningFormattedText(String label) {
        return parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + label + "']//lightning-formatted-text");
    }

    private ElementsCollection getEmailsUnderEmailField(String label) {
        return parent.$$x(".//lightning-layout-item[.//label/text()='" + label + "']//span[@class = 'slds-pill__label']");
    }

    private SelenideElement getEmailErrorUnderEmailField(String fieldLabel) {
        return parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + fieldLabel + "']//div[@class='slds-text-color_error']");
    }

    private SelenideElement crossIconForFieldAndValue(String fieldLabel, String value) {
        return parent.$x(".//slot[@class='slds-slot'][.//label/text()='" + fieldLabel + "']//span[@class = 'slds-pill'][//text()='" + value + "']//button");
    }

    private SelenideElement getButton(String text) {
        return parent.$x(".//button[.//text()='" + text + "']");
    }

    private final String INLINE_CENTER = "{block: 'center', inline: 'nearest'}";

    @Override
    public IQueryLetterOverlay setTo(String toEmail) {
        JavaScriptFunction.waitForPageLoadNew();
        for (int i = 0; i < 5; i++) {
            getInput(UIStrings.TO_COLON).shouldBe(Condition.visible).sendKeys(toEmail);
            getInput(UIStrings.SUBJECT_COLON).shouldBe(Condition.visible).click();
            if(getEmailsUnderEmailField(UIStrings.TO_COLON).texts().size() > 0) {
                break;
            }
        }
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay clearTo() {
        getInput(UIStrings.TO_COLON).shouldBe(Condition.visible).clear();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay setBCC(String bccEmail) {
        getInput(UIStrings.BCC_COLON).shouldBe(Condition.visible).sendKeys(bccEmail);
        getInput(UIStrings.SUBJECT_COLON).shouldBe(Condition.visible).click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay clearBCC() {
        getInput(UIStrings.BCC_COLON).shouldBe(Condition.visible).clear();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay setCC(String ccEmail) {
        getInput(UIStrings.CC_COLON).shouldBe(Condition.visible).sendKeys(ccEmail);
        getInput(UIStrings.SUBJECT_COLON).shouldBe(Condition.visible).click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay setSubject(String subjectToSet) {
        getInput(UIStrings.SUBJECT_COLON).shouldBe(Condition.visible)
                .setValue("")
                .sendKeys(subjectToSet);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public ICaseDetails clickSend() {
        overlaysComponent.clickIcon(SEND_EMAIL);
        return CaseProcessingPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails clickSave() {
        overlaysComponent.clickIcon(SAVE_DRAFT);
        return CaseProcessingPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails clickCancel() {
        getButton(UIStrings.CANCEL).shouldBe(Condition.enabled).execute(JavaScriptFunction.jsClick());
        return CaseProcessingPageFactory.getCaseDetailsPage();
    }

    @Override
    public IQueryLetterUploadFileOverlay clickAdd() {
        getButton(UIStrings.ADD).shouldBe(Condition.enabled).click();
        return UnifiedPageFactory.getQueryLetterUploadFileOverlay();
    }
    @Override
    public IQueryLetterOverlay expandAttachmentsSection() {
        overlaysComponent.clickIcon(ATTACHMENTS);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
    @Override
    public IQueryLetterOverlay clickAddAndUploadFiles(List<String> filePaths) {
        expandAttachmentsSection();
        for (String filePath : filePaths) {
            clickAdd()
                    .uploadFile(filePath);
        }
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay clickAddAndUploadFile(String filePath) {
        expandAttachmentsSection().
                clickAdd()
                .uploadFile(filePath);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public ICaseDetails clickSendAndGetTimestampInLetterOwnerTimeZone(AppUser letterOwner) {
        ZoneId userTimezone = APIPageFactory.getUserQuery().getTimeZoneSidKeyByUsername(letterOwner.getUsername());
        clickSend();
        TestContext.setQueryLetterTimestamp(DateUtil.getCurrentFullDateTimeInSpecifiedTimeZone(userTimezone));
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public ICaseDetails clickSaveAndGetTimestampInLetterOwnerTimeZone(QueryLetterComponentModel queryLetterModel) {
        ZoneId userTimezone = APIPageFactory.getUserQuery().getTimeZoneSidKeyByUsername(TestContext.getAppUser().getUsername());
        clickSave();
        queryLetterModel.setTimestamp(DateUtil.getCurrentFullDateTimeInSpecifiedTimeZoneInMdYyyyFormat(userTimezone));
        return UnifiedPageFactory.getCaseDetailsPage();
    }
    @Override
    public IQueryLetterOverlay verifyMailBody(String expectedMailBody) {
        TimeUtils.tryWaitUntil(() -> !mailBody.text().isEmpty());
        mailBody.scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(mailBody.text(), expectedMailBody);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyMailBodyContainsValue(String mailBodyValue) {
        TimeUtils.tryWaitUntil(() -> !mailBody.text().isEmpty());
        mailBody.scrollIntoView(INLINE_CENTER);
        Assert.assertTrue(mailBody.text().contains(mailBodyValue), "Mail Body doesn`t contain the value :" + mailBodyValue);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay addValueToMailBody(String mailBodyToSet) {
        mailBody.shouldBe(Condition.enabled).click();
        mailBody.scrollIntoView(INLINE_CENTER).sendKeys(mailBodyToSet);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay setMailBody(String mailBodyToSet) {
        mailBody.shouldBe(Condition.enabled).click();
        mailBody.scrollIntoView(INLINE_CENTER).setValue("").sendKeys(mailBodyToSet, Keys.SPACE);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyFrom(String fromEmail) {
        TimeUtils.tryWaitUntil(() -> fromSelectedValue.scrollIntoView(INLINE_CENTER).getText().equals(fromEmail));
        Assert.assertEquals(fromSelectedValue.shouldBe(Condition.visible).getText(), fromEmail);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyTemplateFields(List<String> fieldLabels) {
        ElementsCollection fieldLabelsElements = parent.$$x(".//slot[@class='slds-slot']//label[@class = 'slds-form-element__label']");
        TimeUtils.tryWaitUntil(() -> !fieldLabelsElements.texts().isEmpty());
        Assert.assertEquals(fieldLabelsElements.texts(), fieldLabels);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyTo(List<String> toEmail) {
        TimeUtils.tryWaitUntil(() -> !getEmailsUnderEmailField(UIStrings.TO_COLON).texts().isEmpty());
        Assert.assertEqualsNoOrder(getEmailsUnderEmailField(UIStrings.TO_COLON).texts(), toEmail);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyToValue(String toValue) {
        TimeUtils.tryWaitUntil(() -> getInput(UIStrings.TO_COLON).shouldBe(Condition.visible).scrollIntoView(true).equals(toValue));
        Assert.assertEquals(getInput(UIStrings.TO_COLON).getText(), toValue);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyErrorMessageUnderToFieldIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> !getEmailErrorUnderEmailField(UIStrings.TO_COLON).getText().isEmpty());
        Assert.assertEquals(getEmailErrorUnderEmailField(UIStrings.TO_COLON).getText(), UIStrings.EMAIL_ADDRESS_IS_NOT_VALID);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay deleteTo(String toEmail) {
        TimeUtils.tryWaitUntil(() -> !getEmailsUnderEmailField(UIStrings.TO_COLON).texts().isEmpty());
        crossIconForFieldAndValue(UIStrings.TO_COLON, toEmail).scrollIntoView(true).click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyCC(List<String> ccEmail) {
        TimeUtils.tryWaitUntil(() -> !getEmailsUnderEmailField(UIStrings.CC_COLON).texts().isEmpty());
        Assert.assertEquals(getEmailsUnderEmailField(UIStrings.CC_COLON).texts(), ccEmail);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyErrorMessageUnderCCFieldIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> !getEmailErrorUnderEmailField(UIStrings.CC_COLON).getText().isEmpty());
        Assert.assertEquals(getEmailErrorUnderEmailField(UIStrings.CC_COLON).getText(), UIStrings.EMAIL_ADDRESS_IS_NOT_VALID);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay deleteCC(String ccEmail) {
        TimeUtils.tryWaitUntil(() -> !getEmailsUnderEmailField(UIStrings.CC_COLON).texts().isEmpty());
        crossIconForFieldAndValue(UIStrings.CC_COLON, ccEmail).scrollIntoView(true).click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyBCC(List<String> bccEmail) {
        TimeUtils.tryWaitUntil(() -> !getEmailsUnderEmailField(UIStrings.BCC_COLON).texts().isEmpty());
        Assert.assertEquals(getEmailsUnderEmailField(UIStrings.BCC_COLON).texts(), bccEmail);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyErrorMessageUnderBCCFieldIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> !getEmailErrorUnderEmailField(UIStrings.BCC_COLON).getText().isEmpty());
        Assert.assertEquals(getEmailErrorUnderEmailField(UIStrings.BCC_COLON).getText(), UIStrings.EMAIL_ADDRESS_IS_NOT_VALID);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay deleteBCC(String bccEmail) {
        TimeUtils.tryWaitUntil(() -> !getEmailsUnderEmailField(UIStrings.BCC_COLON).texts().isEmpty());
        crossIconForFieldAndValue(UIStrings.BCC_COLON, bccEmail).scrollIntoView(true).click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifySubject(String subject) {
        Assert.assertEquals(getInput(UIStrings.SUBJECT_COLON).shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).getValue(), subject);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyToFieldOptionsIfReportersWithEmailExist(List<String> toEmails) {
        toDropDownField.shouldBe(Condition.interactable).click();
        ElementsCollection dropDownOptions = parent.$$x(".//slot[@class='slds-slot'][.//label/text()='" + UIStrings.TO_COLON + "']//lightning-base-combobox-item//span[@class='slds-truncate']");
        TimeUtils.tryWaitUntil(() -> !dropDownOptions.texts().isEmpty());
        Assert.assertEquals(Set.of(dropDownOptions.texts()), Set.of(toEmails));
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay selectToFromDropdown(String toEmail) {
        toDropDownField.shouldBe(Condition.interactable).click();
        getToDropDownOption(toEmail)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .execute(jsClick());
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
    @Override
    public IQueryLetterOverlay selectFrom(String fromEmail) {
        toDropDownField.shouldBe(Condition.interactable).click();
        getFromDropDownOption(fromEmail)
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
    @Override
    public IQueryLetterOverlay verifyTheTotalAttachmentsSizeExceedTheLimitOf25MbPopUpIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> theTotalAttachmentsSizeExceedTheLimitOf25MbPopUp.isDisplayed());
        Assert.assertTrue(theTotalAttachmentsSizeExceedTheLimitOf25MbPopUp.isDisplayed(), "PopUp is not displayed");
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifySystemDoesntSupportUploadedFileFormatPopUpIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> systemDoesntSupportUploadedFileFormatPopUp.isDisplayed());
        Assert.assertTrue(systemDoesntSupportUploadedFileFormatPopUp.isDisplayed(), "PopUp is not displayed");
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyAttachmentsTableRowsCount(int expectedRowsCount) {
        TimeUtils.tryWaitUntil(() -> attachmentsFileNames.size() > 0, TimeUtils.TIMEOUT_L);
        getButton(UIStrings.SEND).scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(attachmentsFileNames.size(), expectedRowsCount, "Attachments table rows count is different from expected");
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifyAttachmentFileNames(List<String> expectedAttachmentFileNames) {
        expandAttachmentsSection();
        TimeUtils.tryWaitUntil(() -> attachmentsFileNames.size() > 0);
        List<String> actualFileNames = attachmentsFileNames.texts();
        Assert.assertEquals(actualFileNames.size(), expectedAttachmentFileNames.size(), "List of File Name does not match");
        Assert.assertTrue(actualFileNames.containsAll(expectedAttachmentFileNames), "List of File Name does not match");
        Assert.assertTrue(expectedAttachmentFileNames.containsAll(actualFileNames), "List of File Name does not match");
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterAttachmentDocumentPreview clickOnPreviewAttachment(String attachmentFileName) {
        int windowsCountBeforeClickingAttachmentPreview = getWebDriver().getWindowHandles().size();
        getAttachmentPreviewButton(attachmentFileName).scrollIntoView(INLINE_CENTER).click();
        TimeUtils.tryWaitUntil(() -> getWebDriver().getWindowHandles().size() > windowsCountBeforeClickingAttachmentPreview);
        UnifiedPageFactory.getWrappedGlobalHeader().switchToNewTab();
        return UnifiedPageFactory.getQueryLetterAttachmentDocumentPreview();
    }

    @Override
    public IQueryLetterOverlay verifyThatQueryLetterOverlayIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> parent.isDisplayed());
        Assert.assertTrue(parent.isDisplayed());
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay refreshUntilQueryLetterOverlayIsDisplayed() {
        for (int i = 0; i < 5; i++) {
            if (!parent.isDisplayed()) {
                Selenide.refresh();
            } else {
                break;
            }
        }
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    @Override
    public IQueryLetterOverlay verifySendButtonIsEnabled(boolean isIEnabled) {
        getButton(UIStrings.SEND).scrollIntoView(true);
        TimeUtils.tryWaitUntil(() -> getButton(UIStrings.SEND).isEnabled() == isIEnabled);
        Assert.assertEquals(getButton(UIStrings.SEND).isEnabled(), isIEnabled);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
    @Override
    public IQueryLetterOverlay populateQueryLetterFields(QueryLetterComponentModel queryLetterModel) {
        if (Objects.nonNull(queryLetterModel.getFrom()))
            UnifiedPageFactory.getQueryLetterOverlay().selectFrom(queryLetterModel.getFrom());
        if (Objects.nonNull(queryLetterModel.getTo()))
            UnifiedPageFactory.getQueryLetterOverlay().setTo(queryLetterModel.getTo());
        if (Objects.nonNull(queryLetterModel.getCc()))
            UnifiedPageFactory.getQueryLetterOverlay().setCC(queryLetterModel.getCc());
        if (Objects.nonNull(queryLetterModel.getBcc()))
            UnifiedPageFactory.getQueryLetterOverlay().setBCC(queryLetterModel.getBcc());
        if (Objects.nonNull(queryLetterModel.getBcc()))
            UnifiedPageFactory.getQueryLetterOverlay().setBCC(queryLetterModel.getBcc());
        if (Objects.nonNull(queryLetterModel.getSubject()))
            UnifiedPageFactory.getQueryLetterOverlay().setSubject(queryLetterModel.getSubject());
        if (Objects.nonNull(queryLetterModel.getEmailBody()))
            UnifiedPageFactory.getQueryLetterOverlay().setMailBody(queryLetterModel.getEmailBody());
        if (Objects.nonNull(queryLetterModel.getAttachments())){
            List<String> attachmentsPaths = queryLetterModel.getAttachments().stream().map(File::getAbsolutePath).collect(Collectors.toList());
            UnifiedPageFactory.getQueryLetterOverlay().clickAddAndUploadFiles(attachmentsPaths);
        }
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
}
