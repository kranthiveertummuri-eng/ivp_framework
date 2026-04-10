package web.caseprocessing.ELEM_67165;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.MultipleCaseArchiveWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;

public class VerifyMultipleCaseArchivedTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-69840")})
    @Description("CP worklist->Multiple case archived with 'Case Complete' option")
    @Test
    public void verifyMultipleCaseArchivedTest() {
        InboxComponentModel caseModel = SOQLHelpers.getClosedCase();
        InboxComponentModel caseModel2 = SOQLHelpers.getClosedCase(1);

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new MultipleCaseArchiveWorklistFeature(List.of(caseModel, caseModel2), getCaseCompleteModel()))
                .trigger();
    }

    private CaseComponentModel getCaseCompleteModel() {
        return CaseComponentModel.builder()
                .caseArchive(CASE_COMPLETE)
                .build();
    }
}
