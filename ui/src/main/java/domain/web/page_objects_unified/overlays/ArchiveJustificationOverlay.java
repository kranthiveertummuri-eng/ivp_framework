package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import data.picklists.ArchiveJustificationSnowflake;
import data.sobjectfields.IntakeFields;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.TimeUtils;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class ArchiveJustificationOverlay implements IArchiveJustificationOverlay {

    SelenideElement modalParent = $x("//*[@class='slds-modal__container '][.//h2/text()='" + IntakeFields.ARCHIVE_JUSTIFICATION.getLabel() + "']");
    OverlaysComponent overlaysComponent = new OverlaysComponent(modalParent);

    private final SelenideElement parent = $$("h2").find(Condition.exactText("Archive Justification")).closest(".slds-modal__container");
    private final SelenideElement archiveJustificationField = parent.$x(".//label[text()='" + UIStrings.JUSTIFICATION + "']//following-sibling::div//button");
    private final SelenideElement cancelBtn = parent.$$("button").find(Condition.exactText("Cancel"));
    private final SelenideElement saveBtn = parent.$$("button").find(Condition.exactText("Save"));
    private final SelenideElement archiveJustificationMissedError = parent.$$x(".//*[@data-help-text]").find(Condition.exactText(UIStrings.JUSTIFICATION_REQUIRED));
    private final SelenideElement archiveJustificationOtherMissedError = parent.$$x(".//*[@data-help-message]").find(Condition.exactText(UIStrings.JUSTIFICATION_OTHER_REQUIRED));

    private final ElementsCollection archiveReasons = archiveJustificationField.$$x(".//ancestor::div[contains(@class,'slds-dropdown-trigger')]//lightning-base-combobox-item//span");

    @Override
    public IArchiveJustificationOverlay selectArchiveJustification(ArchiveJustificationSnowflake justification) {
        modalParent.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        clickOnArchiveJustificationDropdown();
        archiveReasons.shouldHave(CollectionCondition.sizeGreaterThan(0))
                .find(Condition.exactText(justification.getLabelLocalized()))
                .scrollIntoView(false)
                .click();
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IIntakeItemRecordPage clickSaveButton() {
        overlaysComponent.clickButton(Button.SAVE.getName());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage clickCancelButton() {
        overlaysComponent.clickButton(Button.CANCEL.getName());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IArchiveJustificationOverlay verifyArchiveJustificationFieldDisplayed() {
        verifyElementDisplayed(archiveJustificationField, true);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IArchiveJustificationOverlay verifyCancelBtnDisplayed() {
        verifyElementDisplayed(cancelBtn, true);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IArchiveJustificationOverlay verifySaveBtnDisplayed() {
        verifyElementDisplayed(saveBtn, true);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IArchiveJustificationOverlay verifyArchiveJustificationMissedErrorDisplayed() {
        verifyElementDisplayed(archiveJustificationMissedError, true);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IArchiveJustificationOverlay verifyArchiveJustificationOtherMissedErrorDisplayed() {
        verifyElementDisplayed(archiveJustificationOtherMissedError, true);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IArchiveJustificationOverlay verifyArchiveReasons(List<ArchiveJustificationSnowflake> invalidReasonList) {
        clickOnArchiveJustificationDropdown();
        invalidReasonList.forEach(reason -> archiveReasons.findBy(Condition.exactText(reason.getLabelLocalized())).shouldBe(Condition.visible));
        clickOnArchiveJustificationDropdown();
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }
    public IInboxItemRecordPage cancel() {
        cancelBtn.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IArchiveJustificationOverlay clickYesButton() {
        overlaysComponent.clickButton(UIStrings.YES);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IArchiveJustificationOverlay verifyPopupOpen() {
        verifyElementDisplayed(parent, true);
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    private void clickOnArchiveJustificationDropdown() {
        archiveJustificationField.shouldBe(enabled).execute(jsClick());
        waitForHTML();
    }
}
