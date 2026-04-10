package web.promethium_sm.filters;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.ELEM_151576_VerifySignificantFilterOnSM_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class VerifySignificantFilter_ELEM151576 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-151576")})
    @Description("To verify the presence and functionality of search filter Significant for ICSR Reporting")
    @Test(groups = {"ELEM-151576", "SanityV8", "V8", "Promethium_SM_Sanity"})
    public void verifySignificantFilter_ELEM151576Test() {
        CaseComponentModel model_SignificantCase = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-151576-1").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-151576-1").getCSR_ID().get(0)))
                .build();

        CaseComponentModel model_InsignificantCase = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-151576-2").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-151576-2").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ELEM_151576_VerifySignificantFilterOnSM_Impl(model_SignificantCase, model_InsignificantCase)).trigger();
    }
}