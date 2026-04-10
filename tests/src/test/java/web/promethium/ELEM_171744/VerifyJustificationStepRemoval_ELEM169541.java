package web.promethium.ELEM_171744;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.changeBU.VerifyBUChangeHistoryValuesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitAndAssignBackToQueueFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

import static data.constans.UIStrings.INTAKE;
import static data.enums.AppUserGroup.QU_US_DATA_ENTRY;
import static data.enums.AppUserGroup.QU_US_INTAKE;

public class VerifyJustificationStepRemoval_ELEM169541 extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;
    private String successToastMessage;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169541_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .originBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .assignedBy(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .justification("User "+AppUser.CASE_INTAKE_US_SUPERVISOR.getName()+" has transferred this record to the Queue")
                .build();

        successToastMessage = QU_US_INTAKE.getName() + " now owns the record";
    }

    @TmsLinks({@TmsLink("ELEM-169541")})
    @Description("Security | CI-Intake | Remove Justification Step | Verify \"Enter Justification Window\" is removed from CI app")
    @Test(groups = {"ELEM-169541", "Formal", "V9", "Promethium"})
    public void verifyJustificationStepRemoval_ELEM169541Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ChangeBusinessUnitAndAssignBackToQueueFeature(INTAKE, successToastMessage, QU_US_INTAKE.getName())).trigger();
        add(new VerifyBUChangeHistoryValuesFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
