package web.promethium_sm.actionSecurity;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyAddReportPermissionsByCaseStatusCP_ELEM152499Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class VerifyAddReportPermissionsByCaseStatusCP_ELEM152499 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152499")})
    @Description("Action Security- CSR_REPORT_CREATE_CP- Verify for different case statuses in CP")
    @Test(groups = {"ELEM-152499", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyAddReportPermissionsByCaseStatusCP_ELEM152499Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152499").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152499").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new VerifyAddReportPermissionsByCaseStatusCP_ELEM152499Impl(caseModel)).trigger();
    }
}