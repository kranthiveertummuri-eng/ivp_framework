package web.actinium.v8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.*;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_158332_Verify_Fields_Updates_For_Vaccination_Details_Section extends NoLoginWebTest {
    private final String productNameAsReported = ProductEncodingTerms.COVISHIELD;
    private List<String> vaccinationDetailsFields;
    private String productIndicator;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158332_CI() {
        vaccinationDetailsFields = List.of(UIStrings.VACCINE_TYPE);
        productIndicator = ProductIndicatorSnowflake.VACCINE.getLabelLocalized();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158332")})
    @Test(description = "CI | Vaccine | Verify UI fields updates for Vaccination details section",
            groups = {"ELEM-158332", "Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_158332_Verify_Fields_Updates_For_Vaccination_Details_Section() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM158332_Impl(productNameAsReported, productIndicator, vaccinationDetailsFields)).trigger();
    }
}
