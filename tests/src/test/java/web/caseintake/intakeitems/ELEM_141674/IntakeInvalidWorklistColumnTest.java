package web.caseintake.intakeitems.ELEM_141674;


import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.FileUtil.getSdModelByFileName;

public class IntakeInvalidWorklistColumnTest extends CIBaseWebTest {
    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-145786")})
    @Description("UAT - CI/CP - Verify \"Invalid\" worklist as a separate worklist in CI/CP app")
    @Test(groups = {"ELEM-145786", "Formal", "V7.2", "UAT"})
    public void intakeInvalidWorklistColumnTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidFeature(intakeItemModel, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(intakeItemModel, INVALID, true))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .trigger();
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel e2bInboxModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(e2bInboxModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(e2bInboxModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(e2bInboxModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .triggerWithoutLogin();
        InboxComponentModel e2bIntake = SOQLHelpers.getIntakeFromInboxId(e2bInboxModel, UserType.STANDARD_USER);
        add(new MarkIntakeInvalidFeature(e2bIntake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(e2bIntake, INVALID, true))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .triggerWithoutLogin();
        InboxComponentModel emailInboxModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(emailInboxModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(emailInboxModel, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(emailInboxModel, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(emailInboxModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(emailInboxModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(emailInboxModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .triggerWithoutLogin();
        InboxComponentModel emailIntake = SOQLHelpers.getIntakeFromInboxId(emailInboxModel, UserType.STANDARD_USER);
        add(new MarkIntakeInvalidFeature(emailIntake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(emailIntake, INVALID, true))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .triggerWithoutLogin();
    }
    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Invalidity Date",
                "Invalidated By",
                "Source of Case",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                "Invalid Justification",
                "Invalid Justification Other");
    }
}