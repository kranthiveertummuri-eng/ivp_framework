package web.caseintake.intakeitems.ELEM_154029;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.audit_trail.VerifyColumnValuesInAuditTrailFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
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

import static data.enums.caseintake.ProductEncodingTerms.WONDER_FLOSSER_US;
import static data.enums.caseintake.ItemStatus.*;
import static data.picklists.ACKStatus.PENDING_ACK;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyE2BReprocessForInternalCaseErrorTest extends CIBaseWebTest {
    InboxComponentModel intake;
    @TmsLinks({@TmsLink("ELEM-158413")})
    @Description("Full IVP | Internal Case Not Created | Verify the intake record is successfully re-processed and the case was created on the same record successfully.")
    @Test(groups = {"ELEM-158413", "SanityV8", "Formal"})
    public void verifyE2BReprocessForInternalCaseErrorTest() {
        File file = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new NavigateToInbox_Impl(inboxItemModel.getId()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new UpdateIntakeStatus(intake.getId(), INT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyIntakeHeaderFeature(getExpectedModel()))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(UIStrings.INTERNAL_CASE_ERROR))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyColumnValuesInAuditTrailFeature(intake.getIntakeItem(), IN_PROGRESS.getLabel(), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new FillProductsComponentFeature(intake, getCodedProductModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .add(new VerifyColumnValuesInAuditTrailFeature(intake.getIntakeItem(), NEW_CASE_CREATED.getLabel(), "Automated Process"))
                .triggerWithoutLogin();
    }
    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(INT_ERROR_CASE_NOT_CREATED)
                .ownerLastName(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .ackStatus(PENDING_ACK)
                .build()
                .editOf(intake);
    }
    private ProductComponentModel getCodedProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_FLOSSER_US)
                .isCoded(true)
                .build();
    }
}
