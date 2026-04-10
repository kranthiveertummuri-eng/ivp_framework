package web.beryllium.CI.study.v_6;

import data.enums.AppUser;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.study.ELEM_124204_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_124204_CI_NoMatchesFoundForProductNameLicenseCountryThatEqualsToCoiSingleMatchForProductName extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_124204_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.CA.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-124204")})
    @Test(groups = {"Beryllium", "English", "Smoke", "ELEM-124204", "V6"},
            alwaysRun = true, description = "CI/CP | Manual Encoding from Study Browser | No matches found for Product Name & License Country that equals to COI + Single match for Product Name -> Verify product variations/licenses and verify that country-related product fields can be edited")
    public void ELEM_124204_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_124204_Impl(
                "WNDG002",
                "WNDG002 Run-In",
                "SODIUM FLUORIDE 1.1% TOOTHPASTE - DENTAL",
                List.of("Flouride"),
                "",
                "United States",
                "FDA-2020-MKT-00033",
                ""
        )).trigger();
    }

}