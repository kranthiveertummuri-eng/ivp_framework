package web.polonium.CI.ack.V8;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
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

import static data.enums.caseintake.StorageFileName.E2B_R2;
import static utils.E2bFormUtil.*;

public class ELEM_167488_VerifyPositiveACKIsGeneratedForHCSwissMedicMHRATest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-167488")})
    @Description("E2B ACK Generation | SINGLE ICSR | Invalid Intake | Verify if Positive ACK is generated for HC, Swiss Medic and MHRA profiles")
    @Test(groups = {"ELEM-167488", "Formal", "ACK", "Inbox", "Regression", "SmokeV8", "V8"})
    public void ELEM_167488_VerifyPositiveACKIsGeneratedForHCSwissMedicMHRATest() {
        File fileHC = getUniqueE2bBpCanadaForm("BP-Canada.xml");
        File fileSwissMedic = getUniqueE2bHaSwissMedicForm("ELEM-131097-HA-SwissMedic.xml");
        File fileMHRA = getUniqueE2bBpMHRAForm("BP-MHRA.xml");
        InboxComponentModel inboxItemModelHC = InboxItemsHelper.InboxItemCompute.createE2BInbox(fileHC);
        InboxComponentModel inboxItemModelSM = InboxItemsHelper.InboxItemCompute.createE2BInbox(fileSwissMedic);
        InboxComponentModel inboxItemModelMHRA = InboxItemsHelper.InboxItemCompute.createE2BInbox(fileMHRA);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelHC, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelHC, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.INVALID_LIT_META_ANALYSIS, false))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModelHC, ACKStatus.POSITIVE_ACK.getName(), UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelSM, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelSM, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.INVALID_LIT_META_ANALYSIS, false))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModelSM, ACKStatus.POSITIVE_ACK.getName(), UserType.STANDARD_USER))
                .triggerWithoutLogin();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelMHRA, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModelMHRA, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.INVALID_LIT_META_ANALYSIS, false))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModelMHRA, ACKStatus.POSITIVE_ACK.getName(), UserType.STANDARD_USER))
                .triggerWithoutLogin();
    }
}
