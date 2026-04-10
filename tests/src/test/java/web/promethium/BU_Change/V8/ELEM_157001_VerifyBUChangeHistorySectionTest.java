package web.promethium.BU_Change.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntakeAndAssignToSelfItemFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBUChangeHistoryGridAttributeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ELEM_157001_VerifyBUChangeHistorySectionTest extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private BusinessUnitChangeHistoryComponentModel businessUnitChangeHistoryModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157001_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getLabelLocalized())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        businessUnitChangeHistoryModel = BusinessUnitChangeHistoryComponentModel.builder()
                .targetBusinessUnit(BusinessUnit.BU_US_GBL.getName())
                .originBusinessUnit(StringUtils.EMPTY)
                .assignedBy(AppUser.CASE_INTAKE_US_SUPERVISOR.getName())
                .justification(UIStrings.INTAKE_CREATED_MANUALLY)
                .dateTime(LocalDateTime.now())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-157001")})
    @Description("Security | CI | BU Change History | Verify UI & Attributes of \"Business Unit Change History\" section")
    @Test(groups = {"ELEM-157001", "SmokeV8", "V8", "Promethium"})
    public void verifyBusinessUnitChangeHistoryTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_US_GBL)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntakeAndAssignToSelfItemFeature(intakeModel.getIntakeId())).trigger();
        add(new VerifyBUChangeHistoryGridAttributeFeature(businessUnitChangeHistoryModel)).trigger();
    }
}
