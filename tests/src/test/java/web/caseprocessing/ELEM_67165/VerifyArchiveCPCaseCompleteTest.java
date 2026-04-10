package web.caseprocessing.ELEM_67165;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.ArchiveCPWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;
import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;

public class VerifyArchiveCPCaseCompleteTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-67807"), @TmsLink("ELEM-68128")})
    @Description("CP worklist->case archival action->Authorized User")
    @Test
    public void verifyArchiveCPCaseCompleteTest() {
        InboxComponentModel caseModel = SOQLHelpers.getClosedCase();
        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new ArchiveCPWorklistFeature(caseModel, getCaseCompleteModel()))
                .add(new ArchiveCPWorklistFeature(caseModel, getCaseOtherModel()))
                .add(new ArchiveCPWorklistFeature(caseModel, getCaseCompleteModel()))
                .trigger();
    }

    private CaseComponentModel getCaseCompleteModel() {
        return CaseComponentModel.builder()
                .caseArchive(CASE_COMPLETE)
                .build();
    }

    private CaseComponentModel getCaseOtherModel() {
        return CaseComponentModel.builder()
                .caseArchive(OTHER)
                .caseArchiveJustificationOther(RandomString.make(5))
                .build();
    }
}
