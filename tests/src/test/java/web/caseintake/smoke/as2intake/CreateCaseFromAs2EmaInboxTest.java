package web.caseintake.smoke.as2intake;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bEmaNewForm;

public class CreateCaseFromAs2EmaInboxTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-119005")})
    @Description("CI | E2B | R2 EMA | Create Case from R2 EMA Inbox")
    @Test(groups = {"ELEM-119005", "E2B","Inbox","Regression","Smoke", "SmokeV7", "R2EMA", "SanityV7"})
    public void createCaseFromAs2EmaInboxTest() {
        File file = getUniqueE2bEmaNewForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
    }
}
