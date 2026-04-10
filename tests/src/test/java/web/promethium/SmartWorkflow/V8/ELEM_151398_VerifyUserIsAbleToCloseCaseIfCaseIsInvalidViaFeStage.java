package web.promethium.SmartWorkflow.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.ELEM_151398_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_151398_VerifyUserIsAbleToCloseCaseIfCaseIsInvalidViaFeStage extends NoLoginWebTest {
    private CaseComponentModel caseModel1;
    private CaseComponentModel caseModel2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_151398_CP() {
        caseModel1 = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-151398-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-151398-CASE01").getCSR_NUMBER().get(0)))
                .build();
        caseModel2 = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-151398-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-151398-CASE02").getCSR_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-151398")})
    @Description("To verify user able to closed case directly when it is invalid via FE stage")
    @Test(groups = {"ELEM-151398", "SmokeV8", "V8", "Promethium"})
    public void VerifyUserIsAbleToCloseCaseIfCaseIsInvalidViaFeStage() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel1.getCaseId())).trigger();
        add(new ELEM_151398_Impl(caseModel1, caseModel2)).trigger();
    }
}
