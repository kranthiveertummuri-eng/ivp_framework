package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.InvalidJustificationReasonRemoved;
import data.picklists.InboxInvalidReason;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.openqa.selenium.Keys;
import utils.LocalizationUtils;
import utils.SeleniumUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.actions;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class MarkAsInvalidOverlay extends AbstractOverlay implements IMarkAsInvalidOverlay {

    SelenideElement parent = $$("h2").find(exactText(LocalizationUtils.translate(UIStrings.MARK_AS_INVALID))).closest(".slds-modal__container"),
            invalidReason = parent.$x(".//label[text()='" + LocalizationUtils.translate(UIStrings.JUSTIFICATION) + "' or text()='" + LocalizationUtils.translate(UIStrings.INVALID_JUSTIFICATION) + "']//following-sibling::div//button"),
            emptyReasonErrorMessage = parent.$$x(".//div[@data-help-text]").find(text(UIStrings.JUSTIFICATION_REQUIRED)),
            emptyCommentErrorMessage = parent.$$x(".//div[@data-help-message]").find(text(UIStrings.JUSTIFICATION_OTHER_REQUIRED)),
            invalidReasonComment = parent.$$x(".//label").findBy(Condition.text(UIStrings.JUSTIFICATION_OTHER)).parent().$x(".//textarea"),
            invalidInboxComment = parent.$$x(".//label").findBy(Condition.text("Invalid Justification - Other Reason")).parent().$x(".//input"),
            invalidJustificationParent = $$("h2").find(exactText("Justification")).closest(".slds-modal__container"),
            invalidJustificationText = invalidJustificationParent.$x(".//div[contains(@class, 'slds-modal__content slds-p-around_medium')]"),
            okButton = invalidJustificationText.$x(".//button[text()='OK']");

    ElementsCollection invalidReasons = invalidReason.$$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item");

    @Override
    public IMarkAsInvalidOverlay selectReason(InboxInvalidReason reason) {
        invalidReason.click();
        invalidReasons.shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(30));
        invalidReason.$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span[text()='" + reason.getName() + "']").scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(10)).click();
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }
    @Override
    public IMarkAsInvalidOverlay selectReason(String reason) {
        OverlaysComponent overlaysComponent = new OverlaysComponent(parent);
        overlaysComponent.selectComboboxField(LocalizationUtils.translate(UIStrings.INVALID_JUSTIFICATION), reason);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay verifyInvalidReasonDisplayed() {
        invalidReason.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay verifyCancelBtnDisplayed() {
        verifyElementDisplayed(getButtonByName(parent, CANCEL), true);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay verifySaveBtnDisplayed() {
        verifyElementDisplayed(getButtonByName(parent, SAVE), true);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }


    @Override
    public IMarkAsInvalidOverlay verifyEmptyReasonErrorMessage() {
        emptyReasonErrorMessage.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        getButtonByName(parent, CANCEL).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void save() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
    }

    @Override
    public IMarkAsInvalidOverlay verifyPopupOpen() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay verifyInvalidReasons(List<InboxInvalidReason> invalidReasonList) {
        invalidReason.click();
        invalidReasonList.forEach(reason -> invalidReasons.findBy(exactText(reason.getName())).shouldBe(visible));
        SeleniumUtils.createScreenshot("Verify Invalid Reasons ");
        actions().sendKeys(Keys.ESCAPE).build().perform();
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay verifyInvalidReasonsNotExist(List<InvalidJustificationReasonRemoved> invalidReasonListRemoved) {
        invalidReason.click();
        invalidReasonListRemoved.forEach(reason -> invalidReasons.findBy(exactText(reason.getReason())).shouldNotBe(visible));
        SeleniumUtils.createScreenshot("Verify Invalid Reasons Not Exist ");
        actions().sendKeys(Keys.ESCAPE).build().perform();
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay verifyEmptyCommentErrorMessage() {
        emptyCommentErrorMessage.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay fillInInvalidReasonComment(String comment) {
        invalidReasonComment.sendKeys(comment);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay fillInvalidInboxComment(String comment) {
        invalidInboxComment.sendKeys(comment);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }
    @Override
    public IMarkAsInvalidOverlay verifyInvalidJustificationText(String inboxInvalidReason) {
        invalidJustificationParent.shouldBe(visible, Duration.ofSeconds(30));
        invalidJustificationText.shouldHave(text(inboxInvalidReason));
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IMarkAsInvalidOverlay clickOnOKButton() {
        okButton.shouldBe(enabled, Duration.ofSeconds(10)).execute(jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }
}
