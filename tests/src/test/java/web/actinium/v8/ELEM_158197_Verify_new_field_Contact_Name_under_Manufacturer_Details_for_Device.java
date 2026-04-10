package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM157824_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM158197_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_158197_Verify_new_field_Contact_Name_under_Manufacturer_Details_for_Device extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158197_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158197")})
    @Test(description = " V8 | CI |Verify new fields added under Device details ",
            groups = {"Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})

    public void ELEM_158197_Verify_new_field_Contact_Name_under_Manufacturer_Details_for_Device() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM158197_Impl()).trigger();
    }
}
