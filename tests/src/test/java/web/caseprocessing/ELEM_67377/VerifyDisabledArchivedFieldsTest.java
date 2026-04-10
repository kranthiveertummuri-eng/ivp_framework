package web.caseprocessing.ELEM_67377;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.VerifyDisabledArchiveFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class VerifyDisabledArchivedFieldsTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-69180"), @TmsLink("ELEM-68907")})
    @Description("CP - Case is not archived -> 'Case archive' sub-section is displayed disabled in a " +
            "'Case overview' section with set of fields")
    @Test
    public void verifyDisabledArchivedFieldsTest() {
        InboxComponentModel caseModel = SOQLHelpers.getReviewCase();

        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_PROCESSING))
                .add(new VerifyDisabledArchiveFieldsFeature(caseModel, false))
                .trigger();
    }
}
