package web.caseintake.inboxitems.ELEM_102150;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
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
import java.util.ArrayList;

import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;

public class E2BPartyIDForR2EMACaseCreation extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111066"), @TmsLink("ELEM-167479")})
    @Description("E2B Party ID | R2 EMA | Case Creation")
    @Test(groups = {"ELEM-111066", "ELEM-167479", "Formal", "ACK", "Inbox", "Regression", "SmokeV7", "R2EMA", "SanityV7"})
    public void e2BPartyIDForR2EMACaseCreation() {
        File file = getUniqueE2bR2EmaNewForm(StorageFileName.E2B_R2_EMA);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), new ArrayList<>(), UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
        // TODO Should be updated to use proper validation of ACK form
    }
}
