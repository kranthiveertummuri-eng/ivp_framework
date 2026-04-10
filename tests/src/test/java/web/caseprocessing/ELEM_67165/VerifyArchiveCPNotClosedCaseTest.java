package web.caseprocessing.ELEM_67165;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.VerifyArchiveCPFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class VerifyArchiveCPNotClosedCaseTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-67890")})
    @Description("CP Worklist->archive case->state is NOT closed")
    @Test
    public void verifyArchiveCPNotClosedCaseTest() {
        InboxComponentModel caseModel = SOQLHelpers.getReviewCase();

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new VerifyArchiveCPFeature(caseModel, true))
                .trigger();
    }
}
