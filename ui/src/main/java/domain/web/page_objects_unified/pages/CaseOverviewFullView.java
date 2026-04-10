package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.sobjectfields.CaseFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.TimeUtils.waitABit;

public class CaseOverviewFullView implements ICaseOverviewFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    private final SelenideElement workFlowState = parent.$x(".//*[text()='"+UiSheetLabelsFromSnowflake_M_Z.WORKFLOW_STATE__ROUTING_HISTORY__NA.getLocalizedLabel()+"']/..//lightning-formatted-text");
    private FullViewComponent fullViewComponent = new FullViewComponent(CaseFields.CASE_SOBJECT_NAME);

    @Override
    public ICaseOverviewFullView verifyCaseSeriousnessCriteria(String label,String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, label, value);
        return UnifiedPageFactory.getCaseOverviewFullView();

    }@Override
    public ICaseOverviewFullView verifyCaseSeriousnessCriteriaCheckboxIsSelected(String label) {
        fullViewComponent.checkIfFieldIsVisible(label);
        Assert.assertTrue(fullViewComponent.isCheckboxSelected(label));
        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView verifyMedicallyConfirmedValue(String MedConf) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Medically confirmed", MedConf);
        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView verifyWorkFlowStateValue(String value) {
        workFlowState.shouldHave(Condition.exactText(value), Duration.ofSeconds(30));
        JavaScriptFunction.waitForHTML(); waitABit();

        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView verifyCountryOfIncidenceValue(String country) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Country of Incidence", country);
        return UnifiedPageFactory.getCaseOverviewFullView();
    }
    @Override
    public ICaseOverviewFullView verifyCaseValidity(String caseValidity) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_VALIDITY__CASE_OVERVIEW__NA.getLocalizedLabel()).equals(caseValidity));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_VALIDITY__CASE_OVERVIEW__NA.getLocalizedLabel()), caseValidity);
        return UnifiedPageFactory.getCaseOverviewFullView();
    }
    @Override
    public ICaseOverviewFullView verifyCaseSeriousCheckBox(Boolean expectedCheckboxState) {
        JavaScriptFunction.waitForHTML(); waitABit();
        Assert.assertEquals(fullViewComponent.isCheckboxSelected("Case Serious?"), expectedCheckboxState);

        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView verifyLifeThreateningCheckBox(Boolean expectedCheckboxState) {
        JavaScriptFunction.waitForHTML(); waitABit();
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.LIFE_THREATENING__CASE_OVERVIEW__NA.getLocalizedLabel()), expectedCheckboxState);

        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView verifyCausedProlongedHospitalizationCheckBox(Boolean expectedCheckboxState) {
        JavaScriptFunction.waitForHTML(); waitABit();
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.CAUSED_PROLONGED_HOSPITALIZATION__EVENT__EVENT_SERIOUSNESS_CRITERIA.getLocalizedLabel()), expectedCheckboxState);

        return UnifiedPageFactory.getCaseOverviewFullView();
    }
    @Override
    public ICaseOverviewFullView verifyMrdJustification(String expectedJustification) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION__CASE_OVERVIEW__NA.getLocalizedLabel()).equals(expectedJustification));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION__CASE_OVERVIEW__NA.getLocalizedLabel()), expectedJustification);
        return UnifiedPageFactory.getCaseOverviewFullView();
    }
    @Override
    public ICaseOverviewFullView verifyMrd(String expectedMrd) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_DATE__CASE_OVERVIEW__NA.getLocalizedLabel()).equals(expectedMrd));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_DATE__CASE_OVERVIEW__NA.getLocalizedLabel()), expectedMrd);
        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView verifyMrdJustificationDescription(String expectedJustificationDescription) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION_DESCRIPTION__CASE_OVERVIEW__NA.getLocalizedLabel()).equals(expectedJustificationDescription));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MRD_JUSTIFICATION_DESCRIPTION__CASE_OVERVIEW__NA.getLocalizedLabel()), expectedJustificationDescription);
        return UnifiedPageFactory.getCaseOverviewFullView();
    }

    @Override
    public ICaseOverviewFullView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getCaseOverviewFullView();
    }


}
