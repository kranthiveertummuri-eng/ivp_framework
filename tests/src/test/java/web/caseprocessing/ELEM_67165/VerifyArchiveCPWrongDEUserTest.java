package web.caseprocessing.ELEM_67165;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.VerifyArchiveCPUnauthorizedUserFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class VerifyArchiveCPWrongDEUserTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-68312")})
    @Description("CP worklist->case archival action->Unauthorized user")
    @Test
    public void verifyArchiveCPWrongDEUserTest() {
        InboxComponentModel caseModel = SOQLHelpers.getClosedCase();
        add(new LoginAndSwitchApp_Impl(AppUser.CP_AUTOMATION_USER, SfAppName.CASE_PROCESSING))
                .add(new VerifyArchiveCPUnauthorizedUserFeature(caseModel))
                .trigger();
    }
}
