package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.*;
import data.picklists.InboxInvalidReason;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

public class MarkAsInvalidInboxOverlay implements IMarkAsInvalidInboxOverlay {

    private final SelenideElement parent = Selenide.$x(".//section[@role='dialog' and .//h2[text()='Mark As Invalid']]");
    private final SelenideElement invalidJustification = parent.$x(".//button[@name='Mark As Invalid']");
    private final ElementsCollection invalidJustificationValues = parent.$$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item");
    private final SelenideElement invalidJustificationError = parent.$x(".//lightning-formatted-text[@class='error-message']");
    private final SelenideElement cancelButton = parent.$x(".//button[normalize-space()='Cancel']");
    private final SelenideElement saveButton = parent.$x(".//button[normalize-space()='Save']");

    @Override
    public IMarkAsInvalidInboxOverlay verifyPopupOpen() {
        parent.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }

    @Override
    public IMarkAsInvalidInboxOverlay verifyInvalidReasonDisplayed() {
        invalidJustification.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }

    @Override
    public IMarkAsInvalidInboxOverlay verifyInvalidJustificationError(String error) {
        invalidJustificationError.shouldHave(Condition.exactText(error), TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }

    @Override
    public IMarkAsInvalidInboxOverlay verifyCancelBtnDisplayed() {
        cancelButton.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }

    @Override
    public IMarkAsInvalidInboxOverlay verifySaveBtnDisplayed() {
        saveButton.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }

    @Override
    public IInboxItemRecordPage clickSave() {
        saveButton.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage clickCancel() {
        cancelButton.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();    }

    @Override
    public IMarkAsInvalidInboxOverlay selectReason(InboxInvalidReason reason) {
        invalidJustification.shouldHave(Condition.visible, TimeUtils.TIMEOUT_XL).click();
        invalidJustificationValues.shouldHave(CollectionCondition.sizeGreaterThan(0));
        invalidJustification.$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span[text()='" + reason.getName() + "']")
                .scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(10)).click();
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }

    @Override
    public IMarkAsInvalidInboxOverlay verifyInvalidReasons(List<InboxInvalidReason> invalidReasonList) {
        invalidJustification.click();
        invalidReasonList.forEach(reason -> invalidJustificationValues.findBy(exactText(reason.getName())).shouldBe(visible));
        SeleniumUtils.createScreenshot("Verify Invalid Reasons ");
        invalidJustification.click();
        return CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
    }
}
