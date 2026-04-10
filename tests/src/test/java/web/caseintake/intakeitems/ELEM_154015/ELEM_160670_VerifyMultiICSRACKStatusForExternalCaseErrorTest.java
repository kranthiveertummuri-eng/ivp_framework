package web.caseintake.intakeitems.ELEM_154015;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.chromium.ClickOnSettingDropdownAndReprocessIntake;
import domain.web.featuresimpl.chromium.ClickOnViewErrorValidateMessageAndClosePopup;
import domain.web.featuresimpl.chromium.UpdateIntakeStatus;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemStatus.*;
import static data.enums.caseintake.StorageFileName.R2_PLUS_MULTIPLE_ICSR;
import static data.picklists.ACKStatus.PENDING_ACK;
import static utils.E2bFormUtil.*;

public class ELEM_160670_VerifyMultiICSRACKStatusForExternalCaseErrorTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-160670")})
    @Description("E2B | Initial Case| Multiple ICSR | Verify the ACK status when user Reprocess the Intake status marked as \"Error: Case Not Created\"")
    @Test(groups = {"ELEM-160670", "FormalV8", "RegressionV8"})
    public void eLEM_160670_VerifyMultiICSRACKStatusForExternalCaseErrorTest() {
        File file = getUniqueE2bR2PlusForm(R2_PLUS_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "Expected 2 intakes, but found " + intakes.size());

        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new UpdateIntakeStatus(intakes.get(0).getId(), ItemStatus.EXT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyIntakeHeaderFeature(getExpectedModel(EXT_ERROR_CASE_NOT_CREATED, intakes.get(0))))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(UIStrings.INTERNAL_CASE_ERROR))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyIntakeHeaderFeature(getExpectedModel(IN_PROGRESS, intakes.get(0))))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new UpdateIntakeStatus(intakes.get(1).getId(), ItemStatus.EXT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyIntakeHeaderFeature(getExpectedModel(EXT_ERROR_CASE_NOT_CREATED, intakes.get(1))))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(UIStrings.INTERNAL_CASE_ERROR))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyIntakeHeaderFeature(getExpectedModel(IN_PROGRESS, intakes.get(1))))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(1)))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .triggerWithoutLogin();
    }
    private InboxComponentModel getExpectedModel(ItemStatus itemStatus, InboxComponentModel intake) {
        return InboxComponentModel.builder()
                .itemStatus(itemStatus)
                .ownerLastName(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .ackStatus(PENDING_ACK)
                .build()
                .editOf(intake);
    }
}