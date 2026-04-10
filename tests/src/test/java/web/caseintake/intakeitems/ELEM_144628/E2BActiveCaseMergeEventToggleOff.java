package web.caseintake.intakeitems.ELEM_144628;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.E2B_ELEM_144628_Case;
import static data.enums.caseintake.StorageFileName.E2B_ELEM_144628_Intake;

public class E2BActiveCaseMergeEventToggleOff extends CIBaseWebTest {
    private String productName = "Product #2";
    private String eventtName = "Event #2";
    private String epaName = "Event - Product Assessment #2";
    private final String intakeErrorMessage = "Error Occurred at Case Processing Application. Case Processing user should reprocess the follow up. Please reach out Case Processing owner of the reference case";
    private final String caseErrorMessage = "System encountered a problem. Give your system admin these details.";
    private final String caseErrorCode = "Error_Code: ERR_EUI_11004";
    private final String caseErrorId = "Error_ID: EID_";

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(TestContext.getIntakeId())
                .intakeNumber(TestContext.getIntakeNumber())
                .build();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(TestContext.getCaseId())
                .caseNumber(TestContext.getCaseNumber())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-144628")})
    @Description("FCCM | Full IVP Mode | Status update | INTERNAL error follow up not created | Active case merge (E2B) with Toggle off for Event")
    @Test(groups = {"ELEM-144628", "Formal", "Regression", "V7.2"})
    public void E2BActiveCaseMergeEventToggleOff() {

        createE2BCase(E2B_ELEM_144628_Case, AppUser.CASE_INTAKE_US_SUPERVISOR, getSDModel());
        createE2BIntake(E2B_ELEM_144628_Intake, AppUser.CASE_INTAKE_US_SUPERVISOR, getSDModel());

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED))
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId()))
                .add(new VerifyPresenceOfFollowUpReceivedNotificationFeature())
                .add(new ClickOnFollowUpReceivedNotificationFeature())
                .add(new OpenCaseComparisonFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(eventtName))
                .add(new ClickOnToggleButtonForSection(Section.EVENT.getValue()))
                .add(new VerifyToggleDisabledForSectionFeature(Section.EVENT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(epaName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new VerifyIntakeStatus(Status.INTERNAL_ERROR_FOLLOW_UP_NOT_CREATED.getName()))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(intakeErrorMessage))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId()))
                .add(new VerifyFollowUpCreatedNotificationFeature())
                .add(new ClickOnFollowUpReceivedNotificationFeature())
                .add(new ClickOnCPViewErrorValidateMessageStatusAndClosePopup(caseErrorMessage, caseErrorCode, caseErrorId))
             .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}