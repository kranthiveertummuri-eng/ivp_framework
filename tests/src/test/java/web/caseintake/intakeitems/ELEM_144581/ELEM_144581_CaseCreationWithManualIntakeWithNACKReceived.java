package web.caseintake.intakeitems.ELEM_144581;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.picklists.Status;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;


@Log
public class ELEM_144581_CaseCreationWithManualIntakeWithNACKReceived extends CIBaseWebTest {
    private final String intakeErrorMessage = "We regret to inform you that we are unable to provide you with any specific error details. We recommend that you contact Case Processor.";
    private final String intakeErrorType = "ERR_ID : ERR-00002. Unable to create case in the safety system Error Code: ERR_CMP_44218 Error_ID: 777112de-adcd-485d-bb4e-311f05da09ad";
    private final String status = "EXT_SYS_NACK";

    @TmsLinks({@TmsLink("ELEM-144581")})
    @Description("Case Intake | CI Only Mode | Status update | EXTERNAL Error case not created | Case creation with Manual Intake with NACK received")
    @Test(groups = {"ELEM-144581", "Formal", "Regression", "V7.2"})
    public void ELEM_144581_CaseCreationWithManualIntakeWithNACKReceived() {

        add(new CreateBasicIntakeFeature())
                .add(new ClickOnCreateCaseFromWithProceedAnywayForCIModeFeature())
                .add(new VerifyIntakeStatus(Status.PENDING_AS_INITIAL.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        String intakeID = TestContext.getIntakeId();
        String owner = AppUser.CASE_INTAKE_US_SUPERVISOR.getName();

        add(new UpdateIntakeStatus(intakeID, ItemStatus.EXT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new UpdateReprocessStatus(intakeID, status, AppUser.CASE_INTAKE_US_SUPERVISOR, intakeErrorType))
                .add(new VerifyIntakeStatus(Status.EXTERNAL_ERROR_CASE_NOT_CREATED.getName()))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(intakeErrorMessage))
                .add(new ClickOnSettingDropdownAndReprocessIntake())
                .add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName()))
                .add(new ClickOnCreateCaseFromWithProceedAnywayForCIModeFeature())
                .add(new VerifyIntakeStatus(Status.PENDING_AS_INITIAL.getName()))
                .add(new UpdateIntakeStatus(intakeID, ItemStatus.NEW_CASE_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new VerifyIntakeOwner(owner))
                .triggerWithoutLogin();
    }
}