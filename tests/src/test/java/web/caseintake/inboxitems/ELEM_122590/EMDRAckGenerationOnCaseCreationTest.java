package web.caseintake.inboxitems.ELEM_122590;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueEMDRForm;

public class EMDRAckGenerationOnCaseCreationTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-135144"))
    @Description("EMDR | Verify +ve ACK is generated on case creation.")
    @Test(groups = {"ELEM-135144", "Formal", "Regression", "eMDR", "SmokeV7"})
    public void eMDRAckGenerationOnCaseCreationTest() {
        File file = getUniqueEMDRForm("eMDR.xml");
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inbox, ACKStatus.POSITIVE_ACK.getName()))
                .triggerWithoutLogin();
    }
}
