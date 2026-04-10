package web.caseprocessing.ELEM_67165;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.ArchiveCPWorklistFeature;
import domain.web.featuresimpl.caseprocessing.VerifyArchiveErrorWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;

public class VerifyArchiveCPOtherTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-67807"), @TmsLink("ELEM-68157"), @TmsLink("ELEM-70809")})
    @Description("CP worklist->case archival action->Authorized User")
    @Test
    public void verifyArchiveCPCaseCompleteTest() {
        InboxComponentModel caseModel = SOQLHelpers.getClosedCase();

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new ArchiveCPWorklistFeature(caseModel, getCaseArchiveModel()))
                .add(new VerifyArchiveErrorWorklistFeature(caseModel))
                .trigger();
    }

    private CaseComponentModel getCaseArchiveModel() {
        return CaseComponentModel.builder()
                .caseArchive(OTHER)
                .caseArchiveJustificationOther(RandomString.make(5))
                .build();
    }
}
