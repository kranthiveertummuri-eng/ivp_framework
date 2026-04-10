package web.promethium.bulkAssignments;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyInboxBulkAssignment_ELEM169831Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyIntakeBulkAssignment_ELEM169905Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class VerifyIntakeBulkAssignments_ELEM169905 extends NoLoginWebTest {

    IntakeComponentModel intakeModel1, intakeModel2, intakeModel3, intakeModel4;
    String justificationText;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169905_CI() {
        String randomString = RandomString.make(10);
        justificationText = "Justification Text " + randomString;
        //Pre-requisite - Creating 4 Intakes [INTAKE0001], [INTAKE0002], [INTAKE0003], [INTAKE0004]
        intakeModel1 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();

        intakeModel2 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();

        intakeModel3 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();

        intakeModel4 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .justificant_type(IntakeJustificationType.MARK_VALID)
                .justificationText(justificationText)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-169905")})
    @Description("Security | CI - Intake | Verify logged in user is able to assign Intake record back to QU, when record BU & User BU is same")
    @Test(groups = {"ELEM-169905", "Formal", "V9", "Promethium"})
    public void verifyIntakeBulkAssignments_ELEM169905Test() {
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel1)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel2)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel3)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel4)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new VerifyIntakeBulkAssignment_ELEM169905Impl(justificationText, List.of(intakeModel1, intakeModel2,
                intakeModel3, intakeModel4))).trigger();
    }
}
