package web.caseprocessing.ELEM_67377;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.EditCPCaseComponentFeature;
import domain.web.featuresimpl.caseprocessing.VerifyArchiveErrorUIFeature;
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
import static org.testng.Assert.assertEquals;

public class VerifyEditingArchivedCaseTest extends NoLoginWebTest {

    private static final String ARCHIVE_JUSTIFICATION = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-69214"), @TmsLink("ELEM-69215")})
    @Description("CP - Case is archived -> Fields successfully updated in 'Case archive' sub-section of " +
            "'Case overview' section on CSR form")
    @Test
    public void verifyEditingArchivedCaseTest() {
        InboxComponentModel caseModel = SOQLHelpers.getArchivedCaseByJustification(CASE_COMPLETE);

        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_PROCESSING))
                .add(new EditCPCaseComponentFeature(caseModel, getCaseModel()))
                .trigger();

        assertEquals(SOQLHelpers.getArchiveJustificationCP(caseModel.getId()), getCaseModel().getCaseArchive().getName(),
                "Case Archive Justification is not modified!");
        assertEquals(SOQLHelpers.getArchiveJustificationOtherCP(caseModel.getId()),
                getCaseModel().getCaseArchiveJustificationOther().equals("") ? null : getCaseModel().getCaseArchiveJustificationOther(),
                "Case Archive Justification Other is not modified!");

        add(new VerifyArchiveErrorUIFeature(caseModel))
                .trigger();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseArchive(OTHER)
                .caseArchiveJustificationOther(ARCHIVE_JUSTIFICATION)
                .build();
    }
}
