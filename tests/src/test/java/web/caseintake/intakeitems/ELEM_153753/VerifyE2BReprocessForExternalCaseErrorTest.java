package web.caseintake.intakeitems.ELEM_153753;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.box.InboxStatusUpdateConfigModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.ClickOnSettingDropdownAndReprocessIntake;
import domain.web.featuresimpl.chromium.ClickOnViewErrorValidateMessageAndClosePopup;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemStatus.ERROR_CASE_NOT_CREATED;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyE2BReprocessForExternalCaseErrorTest extends CIBaseWebTest {

    String errorMessage = "Mandatory field is missing, at least one Product must be present-Testing purpose " + RandomStringUtils.randomAlphabetic(5);
    InboxComponentModel intake;
    @TmsLinks({@TmsLink("ELEM-158663")})
    @Description("CI | E2B | Verify the user is able to Reprocess the Intake status marked as \"External Error: Case Not Created\" from argus")
    @Test(groups = {"ELEM-158663", "SanityV8", "CIOnly"})
    public void verifyE2BReprocessForExternalCaseErrorTest() {
        File file = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new NavigateToInbox_Impl(inboxItemModel.getId()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intake))
                .add(new UpdateIntakeStatusViaComputeAPIFeature(getIntakeStatusConfigModel()))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(errorMessage))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup("Error Code: ERR_CMP_44218"))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .triggerWithoutLogin();
    }

    private InboxStatusUpdateConfigModel getIntakeStatusConfigModel() {
        return InboxStatusUpdateConfigModel.builder()
                .intakeNumber(intake.getIntakeItem())
                .safetySystemCaseId("")
                .status(ERROR_CASE_NOT_CREATED)
                .actionTaken("Case Error")
                .errorDescription(errorMessage)
                .payloadType("CaseData")
                .build();
    }
}
