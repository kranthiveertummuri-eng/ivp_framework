package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.UnarchiveJustificationSnowflake;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.testng.Assert;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class UnarchiveJustificationOverlay implements IUnarchiveJustificationOverlay {
    private final SelenideElement parent = $$("h2").find(exactText("Unarchive Justification")).$x(".//ancestor::section[@role='dialog']"),
            confirmationMessage = parent.$("div.slds-text-heading_small"),
            archiveJustificationField = parent.$x(".//textarea"),
            unarchiveJustificationField = parent.$x(".//label[text()='" + UIStrings.JUSTIFICATION + "']//following-sibling::div//button"),
            cancelBtn = parent.$$("button").find(exactText("Cancel")),
            saveBtn = parent.$$("button").find(exactText("Save")),
            yesBtn = parent.$$("button").find(exactText("Yes")),
            noBtn = parent.$$("button").find(exactText("No")),
            unarchiveJustificationMissedError = parent.$$x(".//*[@data-help-text]").find(text(UIStrings.JUSTIFICATION_REQUIRED)),
            unarchiveJustificationOtherMissedError = parent.$$x(".//div[@data-help-message]").find(text(UIStrings.JUSTIFICATION_OTHER_REQUIRED));

    private final ElementsCollection unarchiveReasons = unarchiveJustificationField.$$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span");

    @Override
    public IUnarchiveJustificationOverlay selectJustification(UnarchiveJustificationSnowflake justification) {
        WaitUtils.until(() -> {
            clickOnUnarchiveJustificationDropdown();
            unarchiveReasons.shouldHave(CollectionCondition.sizeGreaterThan(0))
                    .find(exactText(justification.getLabelLocalized()))
                    .scrollIntoView(false)
                    .click();
        });
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyYesBtnDisplayed() {
        verifyElementDisplayed(yesBtn, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyNoBtnDisplayed() {
        verifyElementDisplayed(noBtn, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifySaveBtnDisplayed() {
        verifyElementDisplayed(saveBtn, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyCancelBtnDisplayed() {
        verifyElementDisplayed(cancelBtn, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyConfirmationMessageDisplayed() {
        verifyElementDisplayed(confirmationMessage, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyUnarchiveJustificationFieldDisplayed() {
        verifyElementDisplayed(unarchiveJustificationField, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyArchivingReason(ArchiveJustificationSnowflake justification) {
        archiveJustificationField.shouldBe(visible, Duration.ofSeconds(20));
        Assert.assertEquals(archiveJustificationField.getValue(), justification.getLabelLocalized(), "Archive justification is not matching");
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay yes() {
        yesBtn.shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveBtn.shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyUnarchiveJustificationMissedErrorDisplayed() {
        verifyElementDisplayed(unarchiveJustificationMissedError, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyArchiveJustificationOtherMissedErrorDisplayed() {
        verifyElementDisplayed(unarchiveJustificationOtherMissedError, true);
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    private void clickOnUnarchiveJustificationDropdown() {
        unarchiveJustificationField.shouldBe(enabled).execute(jsClick());
        waitForHTML();
    }

    @Override
    public IUnarchiveJustificationOverlay verifyUnarchiveReasons(List<UnarchiveJustificationSnowflake> invalidReasonList) {
        clickOnUnarchiveJustificationDropdown();
        invalidReasonList.forEach(reason -> unarchiveReasons.findBy(Condition.exactText(reason.getLabelLocalized())).shouldBe(Condition.visible));
        clickOnUnarchiveJustificationDropdown();
        return UnifiedPageFactory.getUnarchiveJustificationOverlay();
    }

    @Override
    public IIntakeItemRecordPage clickNoButton() {
        noBtn.shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }
}
