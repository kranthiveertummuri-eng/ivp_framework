package web.caseintake.intakeitems.ELEM_148420;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.*;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

public class JapanInternalErrorCaseNotCreatedTest extends CIBaseWebTest {
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_JapanInternalErrorCaseNotCreatedTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
     }

    private final String intakeErrorMessage = "申し訳ありませんが、具体的なエラーの詳細をお知らせすることはできません。ケースプロセッサに連絡することをお勧めします。";
    private final String intakeErrorType = "ERR_ID : ERR-00002. Unable to create case in the safety system Error Code: ERR_CMP_44218 Error_ID: 777112de-adcd-485d-bb4e-311f05da09ad";
    private final String status = "EXT_SYS_NACK";

    @TmsLinks({@TmsLink("ELEM-148999")})
    @Description("Full IVP | JP | Internal Error Case not Created | Verify the error message display in its correct Japanese")
    @Test(groups = {"ELEM-148999", "Formal", "Regression", "Japan"}, enabled = false)
    public void japanInternalErrorCaseNotCreatedTest() {
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).triggerWithoutLogin();
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                    .add(new UpdateIntakeStatus(intakeModel.getIntakeId(),ItemStatus.EXT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR))
                    .add(new UpdateReprocessStatus(intakeModel.getIntakeId(),status, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeErrorType))
                    .add(new VerifyIntakeStatus(Status.INTERNAL_ERROR_CASE_NOT_CREATED.getName()))
                    .add(new ClickOnViewErrorValidateMessageAndClosePopup(intakeErrorMessage))
                    .add(new ClickOnSettingDropdownAndReprocessIntake())
                    .add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName()))
                    .add(new VerifyIntakeHeaderFeature(verifyIntakeModel()))
                    .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }
    private InboxComponentModel verifyIntakeModel(){
        return InboxComponentModel.builder().id(intakeModel.getId())
                .intakeItem(intakeModel.getIntakeNumber())
                .ownerLastName(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()).build();
    }
}