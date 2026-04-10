package web.promethium.SmartWorkflow.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.ELEM_150069_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_150069_VerifyUserIsUnableToCloseCaseIfCaseIsValid extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_150069_CP() {
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-150069").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-150069").getCSR_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-150069")})
    @Description("To verify user should not be able to close case directly when case is VALID")
    @Test(groups = {"ELEM-150069", "SmokeV8","Smoke", "V8", "Promethium"})
    public void VerifyUserIsUnableToCloseCaseIfCaseIsValid() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ELEM_150069_Impl(caseModel)).trigger();
    }
}
