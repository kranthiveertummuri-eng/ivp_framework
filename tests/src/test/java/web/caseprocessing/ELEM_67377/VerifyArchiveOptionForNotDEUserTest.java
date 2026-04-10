package web.caseprocessing.ELEM_67377;

import domain.web.featuresimpl.caseprocessing.VerifyAvailabilityCPArchiveBtnFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

public class VerifyArchiveOptionForNotDEUserTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-69059")})
    @Description("CP - Case with Workflow Status \"Closed\" + tasks and milestones are completed + Current User is Not " +
            "in the DE user group -> 'Archive' option is not displayed in multifunctional dropdown list")
    @Test
    public void verifyArchiveOptionForNotDEUserTest() {
        InboxComponentModel caseModel = SOQLHelpers.getClosedCase();
        UserModel userNotDE = new ConsumerUserDataRepo().getCPSponsorUser();

        add(new VerifyAvailabilityCPArchiveBtnFeature(caseModel, false))
                .triggerCP(userNotDE);

    }
}
