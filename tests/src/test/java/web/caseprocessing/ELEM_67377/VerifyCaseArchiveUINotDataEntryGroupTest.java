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

import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;

public class VerifyCaseArchiveUINotDataEntryGroupTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-69513")})
    @Description("CP - Case is archived and Current User is Not in the DE user group -> 'Case archive' sub-section " +
            "is displayed disabled in a 'Case overview' section with set of fields")
    @Test
    public void verifyCaseArchiveUINotDataEntryGroupTest() {
        InboxComponentModel caseModel = SOQLHelpers.getArchivedCaseByJustification(OTHER);

        add(new LoginAndSwitchApp_Impl(AppUser.CP_AUTOMATION_USER, SfAppName.CASE_PROCESSING))
                .add(new VerifyDisabledArchiveFieldsFeature(caseModel, true))
                .trigger();
    }
}
