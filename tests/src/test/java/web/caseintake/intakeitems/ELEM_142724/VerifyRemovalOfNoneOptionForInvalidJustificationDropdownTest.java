package web.caseintake.intakeitems.ELEM_142724;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidAndVerifyJustificationOptionNotVisibleFeature;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyRemovalOfNoneOptionForInvalidJustificationDropdownTest extends CIBaseWebTest {
    private InboxComponentModel inboxE2B;

    @TmsLinks({@TmsLink("ELEM-142649")})
    @Description("V7.2 |CI | Intake record created manually and via Email channel and E2B -> mark intake as Invalid " +
            "-> Justification DropDown Value 'None' not present.")
    @Test(groups = {"ELEM-142649", "Formal", "Regression", "V7.2"})
    public void verifyRemovalOfNoneOptionForInvalidJustificationDropdownTest() {

        //Manual intake
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new MarkIntakeInvalidAndVerifyJustificationOptionNotVisibleFeature(intakeItemModel))
                .add(new Logout_Impl())
                .trigger();

        //Email intake
        InboxComponentModel inboxEmail = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inboxEmail, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inboxEmail, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inboxEmail, getExtractedCIOMSModel(sdDto)))
                .add(new AcceptSourceGroupFeature(inboxEmail, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxEmail, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidAndVerifyJustificationOptionNotVisibleFeature(inboxEmail))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        //E2B intake
        File inputfile = getUniqueE2bR2Form();
        inboxE2B = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxE2B, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxE2B, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxE2B, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidAndVerifyJustificationOptionNotVisibleFeature(inboxE2B))
                .triggerWithoutLogin();
    }

    private SDDto getExtractedCIOMSModel(SDDto sdDto) {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
}