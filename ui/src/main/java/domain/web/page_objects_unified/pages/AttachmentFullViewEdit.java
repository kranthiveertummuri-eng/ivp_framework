package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.AttachmentFieldsBooleanDto;
import data.models.caseintake.AttachmentComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import java.io.File;
import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.SeleniumUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class AttachmentFullViewEdit implements IAttachmentFullViewEdit {
    private final SelenideElement parent = $x("//div[@class='DESKTOP uiModal open active']//div[contains(@class, 'modal-container')]");
    private final SelenideElement filePlaceholder = $x(".//input[@type='file']");
    private final SelenideElement frame = $x(".//iframe");
    private final SelenideElement uploadButton = $x(".//button/span[text()='" + UIStrings.UPLOAD + "']");
    private final SelenideElement saveButton = parent.$x(".//button[@title='" + UIStrings.SAVE + "']");
    private final SelenideElement saveAndNewButton = parent.$x(".//button[@title='" + UIStrings.SAVE_AND_NEW + "']");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);
    private final SelenideElement fileInput = $x("//input[@type='file']");
    private final SelenideElement documentValidity = $x("//*[contains(@class, 'slds-form-element_stacked')][.//text()='Document Validity']//lightning-formatted-rich-text/span");
    private final SelenideElement cancelThisUploadButton = $x(".//button[@aria-label='" + UIStrings.CANCEL_THIS_UPLOAD + "']");
    private final SelenideElement cancelButtonInFrame = $x(".//button/span[text()='" + UIStrings.CANCEL +"']");

    @Override
    public IAttachmentFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit clickOnSaveButton() {
        saveButton.shouldHave(enabled).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    public IAttachmentFullViewEdit clickOnSaveButtonFullView() {
        fullViewEditComponent.clickOnSaveButton();
        TimeUtils.tryWaitUntil(() -> !fullViewEditComponent.checkIfButtonExists(UIStrings.SAVE));
        waitForHTML();
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit clickOnCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit verifySaveButton(boolean isEnabled) {
        Condition condition = isEnabled ? enabled : Condition.disabled;
        saveButton.shouldBe(exist).shouldBe(condition);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit verifySaveAndNewButton(boolean isEnabled) {
        Condition condition = isEnabled ? enabled : Condition.disabled;
        saveAndNewButton.shouldBe(exist).shouldBe(condition);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit setAttachments(String type) {
        fullViewEditComponent.fillAndSelectInputFieldWithSearchItem(UIStrings.ATTACHMENTS, type);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit setType(String type) {
        fullViewEditComponent.fillAndSelectInputField(UiSheetLabelsFromSnowflake_M_Z.TYPE__ATTACHMENTS__NA.getLocalizedLabel(), type);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit setDescription(String description) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_D_L.DESCRIPTION__ATTACHMENTS__NA.getLocalizedLabel(), description);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit setContainsPII(boolean containsPII) {
        fullViewEditComponent.setValueToCheckboxField(UiSheetLabelsFromSnowflake_A_C.CONTAINS_PII__ATTACHMENT__ATTACHMENTS.getLocalizedLabel(), containsPII);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit uploadFile(String filePath) {
        switchToFileUploadFrame();
        fileInput.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL).sendKeys(filePath);
        uploadButton.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        Selenide.switchTo().defaultContent();
        saveButton.shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL);
        TimeUtils.waitABit(TimeUtils.TIMEOUT_L);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit uploadFileWithOutClickOnUpload(String filePath) {
        switchToFileUploadFrame();
        fileInput.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL).sendKeys(filePath);
        Selenide.switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit fillAllFields(AttachmentComponentModel attachmentComponentModel) {
        if (Objects.nonNull(attachmentComponentModel.getAttachments())) {
            setAttachments(attachmentComponentModel.getAttachments());
        }
        if (Objects.nonNull(attachmentComponentModel.getType())) {
            setType(attachmentComponentModel.getType().getLabelLocalized());
        }
        if (Objects.nonNull(attachmentComponentModel.getDescription())) {
            setDescription(attachmentComponentModel.getDescription());
        }
        if (Objects.nonNull(attachmentComponentModel.getContainsPII())) {
            setContainsPII(attachmentComponentModel.getContainsPII());
        }
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    private void switchToFileUploadFrame() {
        TimeUtils.tryWaitUntil(() -> parent.$x(".//iframe[contains(@title, 'boxUploader')]").exists(), TimeUtils.TIMEOUT_XXL);
        Selenide.switchTo().frame(parent.$x(".//iframe[contains(@title, 'boxUploader')]").shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL));
    }

    @Override
    public IAttachmentFullViewEdit verifyEnabledAllFields(AttachmentFieldsBooleanDto attachmentFieldsBooleanDto) {
        if (Objects.nonNull(attachmentFieldsBooleanDto.getType())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.TYPE__ATTACHMENTS__NA.getLocalizedLabel()), attachmentFieldsBooleanDto.getType(),
                    "Type field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getDateAttached())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.DATE_ATTACHED__ATTACHMENTS__ATTACHMENTS.getLocalizedLabel()), attachmentFieldsBooleanDto.getDateAttached(),
                    "Date Attached field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getDescription())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.DESCRIPTION__ATTACHMENTS__NA.getLocalizedLabel()), attachmentFieldsBooleanDto.getDescription(),
                    "Description field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getLiteratureArticle())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.LITERATURE_ARTICLE__ATTACHMENTS__ATTACHMENTS.getLocalizedLabel()), attachmentFieldsBooleanDto.getLiteratureArticle(),
                    "Literature Article field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getInvalidJustification())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UIStrings.INVALID_JUSTIFICATION), attachmentFieldsBooleanDto.getInvalidJustification(),
                    "Invalid Justification field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getInvalidJustificationOther())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UIStrings.INVALID_JUSTIFICATION_OTHER), attachmentFieldsBooleanDto.getInvalidJustificationOther(),
                    "Invalid Justification other field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getValidJustificationOther())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UIStrings.VALID_JUSTIFICATION_OTHER), attachmentFieldsBooleanDto.getValidJustificationOther(),
                    "Valid Justification Other field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getContainsPII())) {
            Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(UiSheetLabelsFromSnowflake_A_C.CONTAINS_PII__ATTACHMENT__ATTACHMENTS.getLocalizedLabel()), attachmentFieldsBooleanDto.getContainsPII(),
                    "Contains PII field enable state is not as expected");
        }
        if (Objects.nonNull(attachmentFieldsBooleanDto.getDocumentValidity())) {
            documentValidity.shouldHave(Condition.exist, TimeUtils.TIMEOUT_S);
        }
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit uploadFile(File file) {
        switchTo().frame(frame);
        filePlaceholder.uploadFile(file);
        switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit clickUpload() {
        switchTo().frame(frame);
        uploadButton.shouldBe(enabled, Duration.ofSeconds(30)).execute(JavaScriptFunction.jsClick());
        waitForSpinnerToDisappear();
        switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit verifyUploadButtonEnabled(boolean isEnabled) {
        switchTo().frame(frame);
        verifyElementEnabled(uploadButton, isEnabled);
        switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit verifyDocumentValidityEmpty() {
        documentValidity.$x("./img").shouldNot(exist);
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }
    @Override
    public IAttachmentFullViewEdit verifyIsFileDisplayed(String filename, boolean isDisplayed) {
        switchTo().frame(frame);
        SelenideElement file = $x("//div[contains(@class, 'Table__rowColumn')]//div/span[text()='"+filename+"']");
        verifyElementDisplayed(file, isDisplayed);
        switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit clickOnCancelThisUploadButton() {
        switchTo().frame(frame);
        cancelThisUploadButton.scrollIntoView(INLINE_CENTER).shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit clickOnCancelButtonInFrame() {
        switchTo().frame(frame);
        cancelButtonInFrame.scrollIntoView(INLINE_CENTER).shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        switchTo().defaultContent();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullViewEdit clickOnCloseButton() {
        fullViewEditComponent.clickOnCloseThisWindowButton();
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }
}