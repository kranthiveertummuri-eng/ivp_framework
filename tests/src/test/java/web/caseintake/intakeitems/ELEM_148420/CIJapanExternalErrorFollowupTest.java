package web.caseintake.intakeitems.ELEM_148420;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.*;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;

public class CIJapanExternalErrorFollowupTest extends CIBaseWebTest {
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_CIJapanExternalErrorFollowupTest() {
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

    @TmsLinks({@TmsLink("ELEM-149056")})
    @Description("CI Only Mode | JP | External Error Follow up not Created | Verify the error displays in its correct Japanese.")
    @Test(groups = {"ELEM-149056", "Formal", "Regression", "Japan"}, enabled = false)
    public void cIJapanExternalErrorFollowupTest() {
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).triggerWithoutLogin();
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                    .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                    .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                    .add(new VerifyCaseMergeScreenDisplayedFeature())
                    .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                    .add(new VerifyFollowUpCreatedNotificationFeature())
                    .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                    .add(new VerifyIntakeStatus(Status.PENDING_AS_FOLLOW_UP.getName()))
                    .add(new UpdateIntakeStatus(intakeModel.getIntakeId(),Status.INTERNAL_ERROR_FOLLOW_UP_NOT_CREATED.getName(), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR))
                    .add(new UpdateReprocessStatus(intakeModel.getIntakeId(),status, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeErrorType))
                    .add(new VerifyIntakeStatus(Status.INTERNAL_ERROR_FOLLOW_UP_NOT_CREATED.getName()))
                    .add(new ClickOnViewErrorValidateMessageAndClosePopup(intakeErrorMessage))
                    .add(new ClickOnSettingDropdownAndReprocessIntake())
                    .add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName()))
                    .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                    .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                    .add(new VerifyCaseMergeScreenDisplayedFeature())
                    .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                    .add(new VerifyFollowUpCreatedNotificationFeature())
                    .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                    .add(new VerifyIntakeStatus(Status.PENDING_AS_FOLLOW_UP.getName()))
                    .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }
    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-149056-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-149056-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }
}