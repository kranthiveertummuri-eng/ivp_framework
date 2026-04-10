package web.caseintake.inboxitems.ELEM_104710;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SendAndValidateMDNStatusFeature;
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

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class AcceptGroupR3EMAACaseCreationAndVerifyACKAndMDNReceivedStatusTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-100924")})
    @Description("E2B | R3 EMA | Decoded Viewer | Case Creation ->ACK | MDN Received | Decoded ACK report is opened in a new SF tab")
    @Test(groups = {"ELEM-100924", "SanityV7", "R3EMA", "ACK", "MDN"})
    public void acceptGroupR3EMAACaseCreationAndVerifyACKAndMDNReceivedStatus() {
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), UserType.EU_STANDARD_USER))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel, MDNStatusSnowflake.MDN_RECEIVED))
                .triggerWithoutLogin();
    }
}
