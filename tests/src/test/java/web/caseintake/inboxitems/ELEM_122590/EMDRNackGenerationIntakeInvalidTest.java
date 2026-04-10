package web.caseintake.inboxitems.ELEM_122590;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueEMDRForm;

public class EMDRNackGenerationIntakeInvalidTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-135142"))
    @Description("eMDR | Verify NACK is getting generated when intake marks as invalid.")
    @Test(groups = {"ELEM-135142", "Formal", "eMDR", "SmokeV7"})
    public void eMDRNackGenerationIntakeInvalidTest() {
        File file = getUniqueEMDRForm("eMDR.xml");
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        Selenide.sleep(80000);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inbox, ACKStatus.POSITIVE_ACK.getName()))
                .triggerWithoutLogin();
    }
}
