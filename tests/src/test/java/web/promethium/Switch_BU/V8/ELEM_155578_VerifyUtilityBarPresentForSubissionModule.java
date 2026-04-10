package web.promethium.Switch_BU.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.VerifyUtilityBarPresentForSubmissionComponentImpl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_155578_VerifyUtilityBarPresentForSubissionModule extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-155578")})
    @Test(groups = {"ELEM-155578", "Formal", "Smoke", "V8", "Cadmium"}, description = "Security | Submission Module |" +
            " Verify \"Switch Business Unit\" Utility Bar is available for any Submission Module User")
    public void ELEM_155578_VerifyUtilityBarPresentForSubissionModule() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifyUtilityBarPresentForSubmissionComponentImpl(true)).trigger();
    }
}
