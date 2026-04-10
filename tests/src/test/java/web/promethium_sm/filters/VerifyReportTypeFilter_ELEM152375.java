package web.promethium_sm.filters;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.ELEM_152375_VerifyReportTypeFilterOnSMWorklist_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class VerifyReportTypeFilter_ELEM152375 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152375")})
    @Description("Report Type Filter- Verify in Submission Worklist")
    @Test(groups = {"ELEM-152375", "SanityV8", "V8", "Promethium_SM_Sanity"})
    public void verifyReportTypeFilter_ELEM152375Test() {
        CaseComponentModel caseComponentModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152375").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152375").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ELEM_152375_VerifyReportTypeFilterOnSMWorklist_Impl(caseComponentModel))
                .trigger();
    }
}