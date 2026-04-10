package web.beryllium.CI.whodd.v_6;

import data.enums.AppUser;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM_102403_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_102403_CI_ManualEncodingVerifyIfProductIsEncodedWithUnspecifiedCountryThenAllCountryFieldsArePopulatedAsBlank extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_102403_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.CA.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-102403")})
    @Test(groups = {"Beryllium", "ELEM-102403", "Smoke", "English", "V6"},
            alwaysRun = true, description = "V6 | CI/CP | WHODD | Manual-encoding | Verify if product is encoded with Unspecified country then all Country fields are populated as blank")
    public void ELEM102403_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_102403_Impl())
                .trigger();
    }
}