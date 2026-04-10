package web.caseintake.smoke.as2intake;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;

public class CreateNewCaseFromAs2R2PlusInboxTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-119008")})
    @Description("CI | E2B | R2 PLUS | Create Case from R2 PLUS Inbox")
    @Test(groups = {"ELEM-119008", "E2B","Inbox","Regression","Smoke", "SmokeV7", "R2Plus", "SanityV7"})
    public void createNewCaseFromAs2R2PlusInboxTest() {
        File file = getUniqueE2bR2PlusForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .trigger();
    }
}
