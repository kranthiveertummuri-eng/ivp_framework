package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.picklists.InboxValidReason;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.getButtonByName;

public class MarkAsValidOverlay extends AbstractOverlay implements IMarkAsValidOverlay {

    SelenideElement parent = $$("h2").find(Condition.or("parent", Condition.exactText("Mark as valid"), Condition.exactText("Mark as Valid"))).closest(".slds-modal__container"),
            validReason = parent.$x(".//label[text()='" + UIStrings.JUSTIFICATION + "']//following-sibling::div//button"),
            validReasonComment = parent.$$x(".//label").findBy(Condition.text(UIStrings.JUSTIFICATION_OTHER)).parent().$x(".//textarea"),
            invalidJustificationReason = parent.$x(".//span[text()='Invalid Justification']/..//div[@class='slds-form-element__static']"),
            popUpMessage = parent.$x(".//divpcint-justification-selection//div[contains(@class, 'slds-text-heading_small')]"),
            emptyCommentErrorMessage = parent.$$x(".//*[@class='slds-form-element__help']").find(exactText(UIStrings.JUSTIFICATION_OTHER_REQUIRED));

    ElementsCollection validReasons = validReason.$$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item");

    private void clickOnValidJustificationDropdown() {
        validReason.shouldBe(enabled).execute(jsClick());
    }

    @Override
    public IMarkAsValidOverlay selectReason(InboxValidReason reason) {
        clickOnValidJustificationDropdown();
        validReasons.shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(30));
        validReason.$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span[text()='"+reason.getName()+"']")
                .scrollIntoView(true)
                .shouldBe(visible,Duration.ofSeconds(10))
                .click();
        return CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
    }

    @Override
    public void save() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
    }

    @Override
    public IInboxItemRecordPage cancel() {
        getButtonByName(parent, CANCEL).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IMarkAsValidOverlay fillValidReasonCommentAndVerify(String comment) {
        validReasonComment.shouldBe(visible, Duration.ofSeconds(10)).sendKeys(comment);
        return CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
    }
    @Override
    public IMarkAsValidOverlay verifyValidReasons(List<InboxValidReason> validReasonList) {
        validReason.click();
        validReasonList.forEach(reason -> validReasons.findBy(exactText(reason.getName())).shouldBe(visible));
        validReason.click();
        return CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
    }

    @Override
    public IMarkAsValidOverlay verifyEmptyCommentErrorMessage() {
        emptyCommentErrorMessage.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
    }
}
