package web.caseintake.intakeitems.ELEM_144589;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Status;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_144589_InactiveManualCaseMergeWithNACKReceived extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-144589-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-144589-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-144589-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-144589-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private final String intakeErrorMessage = "We regret to inform you that we are unable to provide you with any specific error details. We recommend that you contact Case Processor.";
    private final String intakeErrorType = "ERR_ID : ERR-00002. Unable to create case in the safety system Error Code: ERR_CMP_44218 Error_ID: 777112de-adcd-485d-bb4e-311f05da09ad";
    private final String status = "EXT_SYS_NACK";

    @TmsLinks({@TmsLink("ELEM-144589")})
    @Description("FCCM | CI Only Mode | Status update | External error follow up not created | Inactive case merge (Manual) with NACK received")
    @Test(groups = {"ELEM-144589", "Formal", "Regression", "V7.2"})
    public void ELEM_144589_InactiveManualCaseMergeWithNACKReceived() {

            add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                    .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                    .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                    .add(new VerifyCaseMergeScreenDisplayedFeature())
                    .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                    .add(new VerifyFollowUpCreatedNotificationFeature())
                    .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                    .add(new VerifyIntakeStatus(Status.PENDING_AS_FOLLOW_UP.getName()))
                    .add(new UpdateIntakeStatus(getIntakeModel().getIntakeId(), ItemStatus.EXT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                    .add(new UpdateReprocessStatus(getIntakeModel().getIntakeId(), status, AppUser.CASE_INTAKE_US_SUPERVISOR, intakeErrorType))
                    .add(new VerifyIntakeStatus(Status.EXTERNAL_ERROR_CASE_NOT_CREATED.getName()))
                    .add(new ClickOnViewErrorValidateMessageAndClosePopup(intakeErrorMessage))
                    .add(new ClickOnSettingDropdownAndReprocessIntake())
                    .add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName()))
                    .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                    .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                    .add(new VerifyCaseMergeScreenDisplayedFeature())
                    .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                    .add(new VerifyFollowUpCreatedNotificationFeature())
                    .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                    .add(new VerifyIntakeStatus(Status.PENDING_AS_FOLLOW_UP.getName()))
                    .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
}