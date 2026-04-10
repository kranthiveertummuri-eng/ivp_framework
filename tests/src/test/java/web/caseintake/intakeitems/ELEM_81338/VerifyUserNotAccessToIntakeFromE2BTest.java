package web.caseintake.intakeitems.ELEM_81338;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAccessToIntakeRecord;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static org.testng.Assert.assertEquals;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyUserNotAccessToIntakeFromE2BTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-81906")})
    @Description("Intake item -> Intake created from Inbox via E2B with coded study -> User doesn't have access " +
            "to the current study group -> User is not able to open Intake item")
    @Test(groups = {"ELEM-81906", "Sanity", "SanityV7", "Access"})
    public void verifyUserNotAccessToIntakeFromE2BTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);

        InboxComponentModel updatedModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        assertEquals(SOQLHelpers.getStudyCodingStatusByIntakeId(updatedModel.getId()), "CODED", "Study is not coded!");

        add(new VerifyAccessToIntakeRecord(updatedModel, false))
                .triggerWithoutLogin();

    }
}
