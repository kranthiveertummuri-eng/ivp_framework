package web.caseintake.intakeitems.ELEM_142658;


import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.*;
import data.sobjectfields.IntakeFields;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ELEM_142650_IntakeListWhereStatusIsArchived extends CIBaseWebTest {

    private PatientComponentModel patientComponentModel;
    private IntakeComponentModel intakeInProgress;
    private IntakeComponentModel intakeNewCaseCreated;
    private IntakeComponentModel intakeArchived;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_142650_CI() {
        patientComponentModel = PatientComponentModel.builder()
                .initials("JD_" + System.currentTimeMillis())
                .build();
        intakeInProgress = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        intakeNewCaseCreated = IntakeComponentModel.builder()
                .status(ItemStatus.NEW_CASE_CREATED.getApiName())
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        intakeArchived = IntakeComponentModel.builder()
                .archiveDate(LocalDateTime.now())
                .archiveJustification(ArchiveJustificationSnowflake.NON_COMPANY_PRODUCT_RELATED_REPORTS.getLabelLocalized())
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-142650")})
    @Description("CI | Intake search | Full IVP / CI Only | Intake list where status is 'Archived'")
    @Test(groups = {"ELEM-142650", "Formal", "Regression", "V7.2"})
    public void ELEM_142650_IntakeListWhereStatusIsArchived() {
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeInProgress))
                .add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeNewCaseCreated))
                .add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeArchived))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        add(new CreatePatientForIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeInProgress.getIntakeId(), patientComponentModel))
                .add(new CreatePatientForIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeNewCaseCreated.getIntakeId(), patientComponentModel))
                .add(new CreatePatientForIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeArchived.getIntakeId(), patientComponentModel))
                .triggerWithoutLogin();

        add(new OpenIntakeSearchPageFeature())
                .add(new WaitUntilIntakesAppearInSnowflakeFeature(List.of(intakeInProgress.getIntakeNumber(), intakeNewCaseCreated.getIntakeNumber(), intakeArchived.getIntakeNumber())))
                .triggerWithoutLogin();
        add(new FillPatientInfoOnIntakeSearchFeature(patientComponentModel))
                .add(new SelectIntakeStatusOnIntakeSearchFeature(IntakeFields.ARCHIVED.getLabel()))
                .add(new PerformSearchOnIntakeSearchPageFeature())
                .add(new VerifyIntakeSearchResultsIgnoringOrderFeature(List.of(intakeArchived.getIntakeNumber())))
                .add(new SelectIntakeStatusOnIntakeSearchFeature(UIStrings.NONE))
                .add(new PerformSearchOnIntakeSearchPageFeature())
                .add(new VerifyIntakeSearchResultsIgnoringOrderFeature(List.of(intakeInProgress.getIntakeNumber(), intakeNewCaseCreated.getIntakeNumber())))
                .add(new CheckIncludeArchiveRecordsOnIntakeSearchFeature())
                .add(new PerformSearchOnIntakeSearchPageFeature())
                .add(new VerifyIntakeSearchResultsIgnoringOrderFeature(List.of(intakeInProgress.getIntakeNumber(), intakeNewCaseCreated.getIntakeNumber(), intakeArchived.getIntakeNumber())))
                .triggerWithoutLogin();
    }

}