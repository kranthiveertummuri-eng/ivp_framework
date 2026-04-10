package web.caseintake.intakeitems.ELEM_153753;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.box.InboxStatusUpdateConfigModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateCaseManuallyFromIntakeInCIOnlyModeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateIntakeStatusViaComputeAPIFeature;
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

import static data.enums.caseintake.ItemStatus.ERROR_CASE_NOT_CREATED;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyEmailReprocessForExternalCaseErrorTest extends CIBaseWebTest {

    String errorMessage = "Mandatory field is missing, at least one Patient must be present-Testing purpose " + RandomStringUtils.randomAlphabetic(5);
    InboxComponentModel intake;
    SDDto sdDto;
    @TmsLinks({@TmsLink("ELEM-158805")})
    @Description("CI | Email |Verify the user is able to Reprocess the Intake status marked as \"External Error: Case Not Created\" from argus")
    @Test(groups = {"ELEM-158805", "SanityV8", "CIOnly"})
    public void verifyEmailReprocessForExternalCaseErrorTest() {
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inboxItemModel, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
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
    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
}
