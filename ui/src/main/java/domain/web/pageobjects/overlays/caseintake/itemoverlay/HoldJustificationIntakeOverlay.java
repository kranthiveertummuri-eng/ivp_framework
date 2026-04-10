package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.picklists.HoldJustificationSnowflake;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class HoldJustificationIntakeOverlay extends AbstractOverlay implements IHoldJustificationIntakeOverlay {

    SelenideElement parent = $$("h2").find(Condition.exactText(LocalizationUtils.translate(UIStrings.HOLD_JUSTIFICATION))).closest(".slds-modal__container"),
            invalidReason = parent.$x(".//select"),
            cancel = parent.$$("button").find(Condition.exactText("Cancel")),
            save = parent.$$("button").find(Condition.exactText(LocalizationUtils.translate(UIStrings.SAVE))),
            yesButton = parent.$$("button").find(Condition.exactText("Yes")),
            errorMessage = parent.$$x(".//*[@data-help-text]").find(Condition.text(UIStrings.JUSTIFICATION_REQUIRED)),
            toasterMessage = $x("//div[@class='forceVisualMessageQueue']").$x(".//span[@class='toastMessage slds-text-heading--small forceActionsText']"),
            otherJustificationInput = parent.$x(".//label[text() = '" + LocalizationUtils.translate(UIStrings.JUSTIFICATION_OTHER) + "']").parent().$x(".//textarea"),
            otherJustificationError = parent.$x(".//*[text() = '" + UIStrings.JUSTIFICATION_OTHER_REQUIRED + "']");

    private final SelenideElement holdJustificationField = parent.$x(".//label[text()='" + LocalizationUtils.translate(UIStrings.JUSTIFICATION) + "']//following-sibling::div//button");
    private final ElementsCollection holdReasons = holdJustificationField.$$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span");

    @Override
    public IHoldJustificationIntakeOverlay selectReason(HoldJustificationSnowflake reason) {
        waitForHTML();
        clickOnArchiveJustificationDropdown();
        holdReasons.shouldHave(CollectionCondition.sizeGreaterThan(0))
                .find(Condition.exactText(reason.getLabelLocalized()))
                .scrollIntoView(false)
                .click();
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyJustificationReasonDisplayed() {
        SeleniumUtils.verifyElementDisplayed(invalidReason, true);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyCancelBtnDisplayed() {
        SeleniumUtils.verifyElementDisplayed(cancel, true);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifySaveBtnDisplayed() {
        SeleniumUtils.verifyElementDisplayed(save, true);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyErrorMessageDisplayed() {
        SeleniumUtils.verifyElementDisplayed(errorMessage, true);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        cancel.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage save() {
        save.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyPopupOpen() {
        waitForHTML();
        SeleniumUtils.verifyElementDisplayed(parent, true);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyJustificationReasons(List<HoldJustificationSnowflake> invalidReasonList) {
        waitForHTML();
        clickOnArchiveJustificationDropdown();
        List<String> dropdownList = new ArrayList<>(holdReasons).stream().map(SelenideElement::getText).collect(Collectors.toList());
        Assert.assertTrue(dropdownList.containsAll(invalidReasonList.stream().map(HoldJustificationSnowflake::getLabelLocalized).collect(Collectors.toList())));
        clickOnArchiveJustificationDropdown();
        return this;
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyReleaseToasterMessage(String message) {
        TimeUtils.tryWaitUntil(() -> toasterMessage.getText().equals(message));
        Assert.assertEquals(toasterMessage.getText(), message);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay typeOtherJustification(String message) {
        otherJustificationInput.shouldBe(visible);
        otherJustificationInput.setValue(message);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    @Override
    public IHoldJustificationIntakeOverlay verifyOtherJustificationError() {
        otherJustificationError.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedHoldJustificationOverlay();
    }

    private void clickOnArchiveJustificationDropdown() {
        holdJustificationField.shouldBe(enabled).click(ClickOptions.usingJavaScript());
        waitForHTML();
    }
}
