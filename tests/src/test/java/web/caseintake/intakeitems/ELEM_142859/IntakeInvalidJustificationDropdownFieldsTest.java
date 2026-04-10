package web.caseintake.intakeitems.ELEM_142859;


import data.constans.UIStrings;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ValidateDocumentInEphesoftFrameFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemsCategory.INVALID;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.FileUtil.getSdModelByFileName;

public class IntakeInvalidJustificationDropdownFieldsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144598")})
    @Description("CI | Intake | Mark as Invalid | Validate \"*Invalid Justification\" fields shows all the dropdown value")
    @Test(groups = {"ELEM-144598","SanityV7", "Formal", "V7.2"})
    public void intakeInvalidJustificationDropdownFieldsTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.US_SUPERVISOR_USER);
        add(new MarkIntakeInvalidFeature(intakeItemModel, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intakeItemModel, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel e2bInboxModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(e2bInboxModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(e2bInboxModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .triggerWithoutLogin();
        InboxComponentModel e2bIntake = SOQLHelpers.getIntakeFromInboxId(e2bInboxModel, UserType.STANDARD_USER);
        add(new MarkIntakeInvalidFeature(e2bIntake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(e2bIntake, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(e2bIntake.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .triggerWithoutLogin();
        InboxComponentModel emailInboxModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        final SDDto sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(emailInboxModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(emailInboxModel, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(emailInboxModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(emailInboxModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(emailInboxModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .triggerWithoutLogin();
        InboxComponentModel emailIntake = SOQLHelpers.getIntakeFromInboxId(emailInboxModel, UserType.STANDARD_USER);
        add(new MarkIntakeInvalidFeature(emailIntake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(emailIntake, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(emailIntake.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .triggerWithoutLogin();
    }
}