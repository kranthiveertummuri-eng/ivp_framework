package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.SelenideElement;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import domain.web.page_objects_unified.pages.ICaseComparisonPage;
import domain.web.page_objects_unified.pages.ICaseMergePage;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class AddJustificationOverlay implements IAddJustificationOverlay {

    SelenideElement modalParent = $x("//div[@class='slds-modal__container']");
    //SelenideElement okButton = modalParent.$x(".//button[text()='OK']");
    SelenideElement okButton = $x("//h2[text()=' " + LocalizationUtils.translate("Add Justification") + " ']/ancestor::div[@class=\"slds-modal__container\"]//button[text()='" + LocalizationUtils.translate("OK") + "']");
    SelenideElement cancelButton = modalParent.$x(".//button[text()='Cancel']");
    //SelenideElement otherCommentsTxt = modalParent.$x(".//textarea[contains(@name,'otherComments')]");
    SelenideElement otherCommentsTxt = $x("//textarea[contains(@name,'otherComments')]");
    SelenideElement caseStatusInMergeScreen = $x(" //div[starts-with(@class,'slds-border_right')]//label[@class='slds-form-element__label header-font-minor-margin']");
    SelenideElement justification = $x("//button[@aria-label='Justification, Select an Option']");
    ICaseComparisonPage caseComparison = CaseIntakePageFactory.getCaseComparisonPage();
    ICaseMergePage caseMerge = CaseIntakePageFactory.getCaseMerge();

    //FOR other environment
    @Override
    public IAddJustificationOverlay selectJustification(String justification) {
        modalParent.shouldBe(visible, Duration.ofSeconds(40));
        $x("//button[contains(@aria-label,'Justification')]").shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        $x("//span[@title='" + justification + "']").shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).execute(jsClick());
        return UnifiedPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IAddJustificationOverlay markSuspectedFollowUpAndProvideJustification() {
        caseComparison.selectRelationship(RelationshipStatus.SUSPECTED_FOLLOW_UP.getStatus())
                .clickOnSaveButton();
        selectJustification(Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED.getValue())
                .clickOkButton();
        return UnifiedPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IAddJustificationOverlay selectRelationshipStatusAndProvideJustification(RelationshipStatus relationshipStatus, Justification justification) {
        caseComparison.selectRelationship(LocalizationUtils.translate(relationshipStatus.getStatus()))
                .clickOnSaveButton();
        selectJustification(justification.getValue())
                .clickOkButton();
        return UnifiedPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IAddJustificationOverlay selectRelationshipStatusAndProvideJustificationWithoutSectionsExpanding(RelationshipStatus relationshipStatus, Justification justification) {
        caseComparison.selectInactiveRelationship(LocalizationUtils.translate(relationshipStatus.getStatus()))
                .clickOnSaveButton();
        selectJustification(justification.getValue())
                .clickOkButton();
        return UnifiedPageFactory.getAddJustificationOverlay();
    }

    @Override
    public IDuplicateSearchPage clickOkButton() {
        okButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        okButton.shouldNotBe(visible, Duration.ofSeconds(20));
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getDuplicateSearchOverlay();
    }
}
