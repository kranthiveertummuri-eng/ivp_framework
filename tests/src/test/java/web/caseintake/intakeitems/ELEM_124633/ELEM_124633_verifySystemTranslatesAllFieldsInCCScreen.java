package web.caseintake.intakeitems.ELEM_124633;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_124633_verifySystemTranslatesAllFieldsInCCScreen extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-124633-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-124633-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-124633-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-124633-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-124633")})
    @Description("UI | FCCM JAPAN |Full IVP=False |Verify that system translates all the fields in CC screen.")
    @Test(groups = {"ELEM-124633", "Smoke", "V7", "Japan", "CI"})
    public void ELEM_124633_verifySystemTranslatesAllFieldsInCCScreen() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyHeaderFieldsOnCaseCompareFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new VerifyToggleDisabledForSectionFeature(Section.CASE_OVERVIEW.getValue())).triggerWithoutLogin();
        add(new VerifyHeaderFieldsOnCaseCompareFeature()).triggerWithoutLogin();
    }
}