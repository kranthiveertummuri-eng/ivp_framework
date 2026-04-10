package web.polonium.CI.ack.V8;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;

import static data.enums.caseintake.StorageFileName.E2B_R2;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;

public class ELEM_167491_VerifyACKIsNotTriggeredForOnHoldArchiveStatusesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-167491")})
    @Description("E2B ACK Generation | SINGLE ICSR | Verify ACK should not get triggered for On Hold, Archive statuses using R2 File")
    @Test(groups = {"ELEM-167491", "Formal", "ACK", "Inbox","Regression"})
    public void ELEM_167491_VerifyACKIsNotTriggeredForOnHoldArchiveStatusesTest() {
        File file=getUniqueE2bR2NewForm(E2B_R2);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        InboxComponentModel model = InboxComponentModel.builder().ackStatus(ACKStatus.PENDING_ACK).build().editOf(inboxItemModel);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ArchiveIntakeFeature(ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS, false, AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyInboxHeaderFeature(model))
                .add(new UnarchiveIntakeFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyInboxHeaderFeature(model))
                .add(new PutIntakeOnHoldFeature(inboxItemModel))
                .add(new VerifyInboxHeaderFeature(model))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
}
