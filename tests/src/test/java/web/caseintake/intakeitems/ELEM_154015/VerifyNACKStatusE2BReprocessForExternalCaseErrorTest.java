package web.caseintake.intakeitems.ELEM_154015;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.chromium.ClickOnSettingDropdownAndReprocessIntake;
import domain.web.featuresimpl.chromium.ClickOnViewErrorValidateMessageAndClosePopup;
import domain.web.featuresimpl.chromium.UpdateIntakeStatus;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemStatus.*;
import static data.picklists.ACKStatus.*;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyNACKStatusE2BReprocessForExternalCaseErrorTest extends CIBaseWebTest {

    String errorMessage = "Error: Case Not created, more details are not available for this Intake.";
    InboxComponentModel intake;
    @TmsLinks({@TmsLink("ELEM-157698")})
    @Description("Full IVP | E2B | Verify the NACK status when user Reprocess the Intake status marked as \"Error: Case Not Created\" to Mark as Invalid")
    @Test(groups = {"ELEM-157698", "SanityV8"})
    public void verifyNACKStatusE2BReprocessForExternalCaseErrorTest() {
        File file = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new NavigateToInbox_Impl(inboxItemModel.getId()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new UpdateIntakeStatus(intake.getId(), EXT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyIntakeHeaderFeature(getExpectedModel(EXT_ERROR_CASE_NOT_CREATED, PENDING_ACK)))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(errorMessage))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyIntakeHeaderFeature(getExpectedModel(IN_PROGRESS, PENDING_ACK)))
                .add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, POSITIVE_ACK.getName()))
                .triggerWithoutLogin();
    }
    private InboxComponentModel getExpectedModel(ItemStatus itemStatus, ACKStatus aCKStatus) {
        return InboxComponentModel.builder()
                .itemStatus(itemStatus)
                .ownerLastName(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .ackStatus(aCKStatus)
                .build()
                .editOf(intake);
    }
}
