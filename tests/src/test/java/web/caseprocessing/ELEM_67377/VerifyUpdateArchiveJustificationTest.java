package web.caseprocessing.ELEM_67377;

import domain.web.featuresimpl.caseprocessing.UpdateCPArchiveStatusFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;
import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;

public class VerifyUpdateArchiveJustificationTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-70386")})
    @Description("CP - Case is archived -> 'Archive Justification' and 'Archive Justification other' fields " +
            "successfully updated via 'Archive' option in multifunctional dropdown list")
    @Test
    public void verifyUpdateArchiveJustificationTest() {
        InboxComponentModel caseModel = SOQLHelpers.getArchivedCaseByJustification(CASE_COMPLETE);
        UserModel userDE = new ConsumerUserDataRepo().getCPSupervisorUser();

        add(new UpdateCPArchiveStatusFeature(caseModel, getCaseArchiveModel()))
                .triggerCP(userDE);
    }

    private CaseComponentModel getCaseArchiveModel() {
        return CaseComponentModel.builder()
                .caseArchive(OTHER)
                .caseArchiveJustificationOther(RandomString.make(5))
                .build();
    }
}
