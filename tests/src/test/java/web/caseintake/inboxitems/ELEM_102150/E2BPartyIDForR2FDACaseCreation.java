package web.caseintake.inboxitems.ELEM_102150;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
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
import java.util.ArrayList;

import static data.enums.caseintake.StorageFileName.E2B_R2;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;

public class E2BPartyIDForR2FDACaseCreation extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111064")})
    @Description("E2B Party ID | R2 FDA | Case Creation")
    @Test(groups = {"ELEM-111064", "Formal", "ACK", "Inbox","Regression", "SmokeV7", "R2FDA", "SanityV7"})
    public void e2BPartyIDForR2FdaCaseCreation() {
        File file=getUniqueE2bR2NewForm(E2B_R2);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), new ArrayList<>(), UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        // TODO Should be updated to use proper validation of ACK form
    }
}
