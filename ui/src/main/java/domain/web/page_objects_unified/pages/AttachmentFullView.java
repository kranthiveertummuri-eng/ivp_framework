package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import data.models.caseintake.AttachmentComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.overlays.IAttachmentDocumentPreview;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.TIMEOUT_L;
import static utils.TimeUtils.TIMEOUT_XL;

public class AttachmentFullView implements IAttachmentFullView {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    SelenideElement documentValidity = parent.$x(".//lightning-output-field[normalize-space()='" + UIStrings.DOCUMENT_VALIDITY + "']//img");
    SelenideElement invalidJustification = parent.$x(".//lightning-output-field[./span[normalize-space()='" + UIStrings.INVALID_JUSTIFICATION + "']]//lightning-formatted-text");
    SelenideElement validJustificationOther = parent.$x(".//lightning-output-field[./span[normalize-space()='" + UIStrings.VALID_JUSTIFICATION_OTHER + "']]//lightning-formatted-text");
    SelenideElement invalidJustificationOther = parent.$x(".//lightning-output-field[./span[normalize-space()='" + UIStrings.INVALID_JUSTIFICATION_OTHER + "']]//lightning-formatted-text");
    SelenideElement attachment = parent.$x(".//lightning-output-field[./span[normalize-space()='" + UIStrings.ATTACHMENT + "']]//a");
    SelenideElement markAsInvalid = parent.$x(".//button[@title='" + Button.MARK_AS_INVALID.getName() + "']");
    SelenideElement markAsValid = parent.$x(".//button[@title='" + UIStrings.MARK_AS_VALID + "'] | //button[@title='" + UIStrings.MARK_AS_VALID_LOWER_CASE + "']");
    SelenideElement deleteIcon_LHS = $x("(//section[contains(@class,'tabContent active')]//span[contains(text(), 'Attachment')]//ancestor::span[contains(@class, '_Grid')]//tr//button[@name='delete'])[1]");
    SelenideElement delete_continueBtn = $x("//button[@name='ok']");
    SelenideElement edit = parent.$x(".//button[@title='" + Button.EDIT.getName() + "']");
    SelenideElement dateAttached = parent.$x(".//p[./div/label[normalize-space()='" + UIStrings.DATE_ATTACHED + "']]//lightning-formatted-text");

    @Override
    public IAttachmentFullView verifyType(String expectedType) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.TYPE__ATTACHMENTS__NA.getLocalizedLabel()).equals(expectedType));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.TYPE__ATTACHMENTS__NA.getLocalizedLabel()), expectedType);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyDescription(String expectedDescription) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DESCRIPTION__ATTACHMENTS__NA.getLocalizedLabel()), expectedDescription);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyAllFields(AttachmentComponentModel attachmentComponentModel) {
        if (Objects.nonNull(attachmentComponentModel.getType())) {
            verifyType(attachmentComponentModel.getType().getLabelLocalized());
        }
        if (Objects.nonNull(attachmentComponentModel.getDescription())) {
            verifyDescription(attachmentComponentModel.getDescription());
        }
        if (Objects.nonNull(attachmentComponentModel.getValidity())) {
            verifyDocumentValidity(attachmentComponentModel.getValidity());
        }
        if (Objects.nonNull(attachmentComponentModel.getDateAttached())) {
            verifyDateAttached(attachmentComponentModel.getDateAttached());
        }
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView deleteRecord_LHS() {
        deleteIcon_LHS.shouldBe(visible, Duration.ofSeconds(2)).shouldBe(visible).click(ClickOptions.usingJavaScript());
        delete_continueBtn.shouldBe(visible, Duration.ofSeconds(2)).shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyDocumentValidity(boolean isValid) {
        String value = isValid ? "Correct" : "Wrong";
        TimeUtils.waitABit(TIMEOUT_XL);
        Assert.assertTrue(documentValidity.getWrappedElement().getAttribute("src").contains(value));
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyInvalidJustification(String value) {
        Assert.assertEquals(invalidJustification.getText(), value);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyValidJustificationOther(String value) {
        Assert.assertEquals(validJustificationOther.getText(), value);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyInvalidJustificationOther(String value) {
        Assert.assertEquals(invalidJustificationOther.getText(), value);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyAttachment(String value) {
        attachment.shouldHave(visible, TimeUtils.TIMEOUT_XL).shouldHave(exactText(value));
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView clickMarkAsInvalid() {
        markAsInvalid.shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView clickMarkAsValid() {
        markAsValid.execute(jsClick());
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyMarkAsValidButtonPresent(boolean isPresent) {
        Assert.assertEquals(markAsValid.isDisplayed(), isPresent);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyMarkAsInvalidButtonPresent(boolean isPresent) {
        waitForHTML();
        TimeUtils.tryWaitUntil(() -> markAsInvalid.exists() == isPresent);
        Assert.assertEquals(markAsInvalid.exists(), isPresent);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyEditButtonPresent(boolean isPresent) {
        waitForHTML();
        TimeUtils.tryWaitUntil(() -> edit.exists() == isPresent, TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(edit.exists(), isPresent);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullViewEdit clickOnEditAttachment() {
        edit.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getAttachmentFullViewEdit();
    }

    @Override
    public IAttachmentFullView verifyAttachmentHyperLinkPresent(String fileName) {
        SelenideElement attachmentLink = parent.$x(".//span/a[text()='" + fileName + "']");
        Assert.assertTrue(attachmentLink.isDisplayed());
        Assert.assertTrue(attachmentLink.isEnabled());
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentDocumentPreview clickAttachmentHyperLink(String fileName) {
        parent.$x(".//span/a[contains(text(), '" + fileName + "')]").shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getAttachmentDocumentPreview();
    }

    @Override
    public IAttachmentFullView verifyVisibleAllFields() {
        waitForHTML();
        fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_M_Z.TYPE__ATTACHMENTS__NA.getLocalizedLabel());
        fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_D_L.DATE_ATTACHED__ATTACHMENTS__ATTACHMENTS.getLocalizedLabel());
        fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_D_L.DESCRIPTION__ATTACHMENTS__NA.getLocalizedLabel());
        fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_D_L.LITERATURE_ARTICLE__ATTACHMENTS__ATTACHMENTS.getLocalizedLabel());
        fullViewComponent.checkIfFieldExists(UIStrings.INVALID_JUSTIFICATION);
        fullViewComponent.checkIfFieldExists(UIStrings.INVALID_JUSTIFICATION_OTHER);
        fullViewComponent.checkIfFieldExists(UIStrings.VALID_JUSTIFICATION_OTHER);
        fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_A_C.CONTAINS_PII__ATTACHMENT__ATTACHMENTS.getLocalizedLabel());
        fullViewComponent.checkIfFieldExists(UIStrings.DOCUMENT_VALIDITY);
        fullViewComponent.checkIfFieldExists(UIStrings.ATTACHMENT);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyAttachmentMarkAsInvalidAndEditButtonsAreAvailable(boolean shouldBeAvailable) {
        verifyEditButtonPresent(shouldBeAvailable);
        verifyMarkAsInvalidButtonPresent(shouldBeAvailable);
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyDateAttached(LocalDateTime dateAttached) {
        String actual = this.dateAttached.getText();
        LocalDateTime parsed = LocalDateTime.parse(actual, new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-yyyy hh:mm a").toFormatter());
        Assert.assertTrue(ChronoUnit.MINUTES.between(dateAttached, parsed) <= 5);
        return UnifiedPageFactory.getAttachmentFullView();
    }
}
