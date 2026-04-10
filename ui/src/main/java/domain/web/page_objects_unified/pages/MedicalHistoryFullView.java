package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class MedicalHistoryFullView implements IMedicalHistoryFullView {

    private final SelenideElement parent = $x("//div[contains(@class,'oneWorkspace active')]");////section[@class='tabContent active']
    private final SelenideElement el = $x("//span[text()='Comments']/parent::lightning-output-field//*[@class='slds-form-element__static']");
    private final SelenideElement comment = $$x("//*[text()='Comments']/parent::*//*[@class='slds-form-element__static']").get(2);


    @Override
    public IMedicalHistoryFullView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyConditionType(String condType) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Condition Type", condType);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyStartDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date NF", nfValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyStartDate(String startDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date", startDateValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyEndDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "End Date NF", nfValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyEndDate(String endDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "End Date", endDateValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }


    @Override
    public IMedicalHistoryFullView verifyContinuing(String continuingValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Continuing", continuingValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyContinuingNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Continuing NF", nfValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyConditionAsReported(String condAsRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Condition As Reported", condAsRepoValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyConditionMedDRALLT(String condMedDRALLTValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Condition - MedDRA LLT", condMedDRALLTValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }

    @Override
    public IMedicalHistoryFullView verifyConditionMedDRAPT(String condMedDRAPTValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Condition - MedDRA PT", condMedDRAPTValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }


    @Override
    public IMedicalHistoryFullView verifyFamilyHistoryCB(String familyHistCB) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Family History", familyHistCB);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }


    @Override
    public IMedicalHistoryFullView verifyComments(String commentValue) {
        comment.shouldBe(visible, Duration.ofSeconds(10));
        Assert.assertEquals(comment.getText(), commentValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewPage();
    }
}
