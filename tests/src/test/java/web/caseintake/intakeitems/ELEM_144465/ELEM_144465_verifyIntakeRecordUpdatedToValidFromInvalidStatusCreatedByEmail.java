package web.caseintake.intakeitems.ELEM_144465;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_144465_verifyIntakeRecordUpdatedToValidFromInvalidStatusCreatedByEmail extends CIBaseWebTest {

    SDDto sdDto;
    InboxComponentModel inboxItemModel;
    InboxComponentModel intake;

    @TmsLinks({@TmsLink("ELEM-144465")})
    @Description("CI | Mark Intake as Valid | Intake record is updated to Valid from Invalid status (Intake created by Email)")
    @Test(groups = {"ELEM-144465", "Formal", "V7.2"})
    public void ELEM_144465_verifyIntakeRecordUpdatedToValidFromInvalidStatusCreatedByEmail() {

        inboxItemModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inboxItemModel, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inboxItemModel, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();

        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);

        add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForIntakeFeature(intake, GENERAL, false))
                .add(new SearchForIntakeFeature(intake, INVALID, true))
                .add(new MarkIntakeValidFeature(intake, InboxValidReason.ADDITIONAL_INFORMATION_RECEIVED, InboxInvalidReason.NOT_VALID_AE_INFORMATION.getName()))
                .add(new SearchForIntakeFeature(intake, INVALID, false))
                .add(new SearchForIntakeFeature(intake, GENERAL, true))
                .add(new VerifyIntakeListViewColumnsFeature(GENERAL, getColumnList()))
                .add(new VerifyIntakeHeaderFeature(IntakeValues()))
                .triggerWithoutLogin();
    }

    private InboxComponentModel IntakeValues() {
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS)
                .ownerLastName(AppUser.US_GLOBAL_INTAKE_USER_1.getName())
                .intakeItem(intake.getIntakeItem())
                .id(intake.getId())
                .build();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus(DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Assignee",
                "Source of Case",
                "Status",
                "E2B Form Type",
                "Case Category",
                "Local Receipt Date",
                "Reporter Country",
                "Manufacturer Receipt Date",
                "Valid Justification",
                "Valid Justification Other");
    }
}