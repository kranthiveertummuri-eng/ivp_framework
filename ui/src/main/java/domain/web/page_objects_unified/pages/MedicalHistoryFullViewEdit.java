package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class MedicalHistoryFullViewEdit implements IMedicalHistoryFullViewEdit {


    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    private final SelenideElement stDate = parent.$$("label").findBy(text("Start Date")).parent().$x(".//input");
    private final SelenideElement endDate = parent.$$("label").findBy(text("End Date")).parent().$x(".//input");

    private final SelenideElement condAsRepo = parent.$$("label").findBy(text("Condition As Reported")).parent().$x(".//input");

    private final SelenideElement comments = parent.$$("label").findBy(text("Comments")).parent().$x(".//textarea[contains(@name, 'Comments_EN')]");


    @Override
    public IMedicalHistoryFullViewEdit selectConditionType(String condType) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Condition Type", condType);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit selectStartDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Start_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Start_Date", nfValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();

    }

    @Override
    public IMedicalHistoryFullViewEdit setStartDate(String startDateValue) {
        stDate.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).setValue(startDateValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit selectEndDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("End_Date", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("End_Date", nfValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();

    }

    @Override
    public IMedicalHistoryFullViewEdit setEndDate(String endDateValue) {
        endDate.shouldBe(Condition.visible, Duration.ofSeconds(30)).setValue(endDateValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit checkEndDateFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "End_Date__c");
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit selectContinuing(String continuingValue) {
        getCaseProcessingComponents(parent, "Continuing", this).selectItem(continuingValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit selectContinuingNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Continuing", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Continuing", nfValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit setConditionAsReported(String condAsRepoValue) {
        condAsRepo.shouldBe(Condition.visible, Duration.ofSeconds(30)).setValue(condAsRepoValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit checkConditionMedDRALLTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Condition - MedDRA LLT");
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit checkConditionMedDRAPTFieldDisabled() {
        getCaseProcessingComponents(parent, this).verifyFieldDisabled(parent, "Condition - MedDRA PT");
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }

    @Override
    public IMedicalHistoryFullViewEdit selectFamilyHistoryCB(String familyHistCB) {
        getCaseProcessingComponents(parent, this).selectDeselectCheckbox(parent, "Family History", familyHistCB);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }


    @Override
    public IMedicalHistoryFullViewEdit setComments(String commentValue) {
        comments.shouldBe(Condition.visible, Duration.ofSeconds(30)).setValue(commentValue);
        return UnifiedPageFactory.getMedicalHistoryFullViewEditPage();
    }


}
