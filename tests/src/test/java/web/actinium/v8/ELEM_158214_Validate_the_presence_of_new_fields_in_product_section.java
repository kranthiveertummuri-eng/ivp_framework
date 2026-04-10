package web.actinium.v8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyFormulationEDQMLabelAndFieldIsDisabled_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyFormulationEDQMValue_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Listeners(utils.TestListener.class)
public class ELEM_158214_Validate_the_presence_of_new_fields_in_product_section extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private List<String> products = List.of(
            ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH,
            ProductEncodingTerms.COVISHIELD,
            ProductEncodingTerms.CREAM);
    private Map<String,String> productsAndFormulationEDQM = Map.of(
            ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH,"PDF-10219000",
            ProductEncodingTerms.COVISHIELD,"PFT-22010",
            ProductEncodingTerms.CREAM,"BDF-0096");

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_157809_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158214")})
    @Test(description = " V8 | CI | Verify the new field Formulation (EDQM) under Product Information ",
            groups = {"Actinium_Sanity", "Actinium_Formal", "Actinium_v8"})

    public void ELEM_158214_Validate_the_presence_of_new_fields_in_product_section() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        products.forEach(product ->
                add(new VerifyFormulationEDQMLabelAndFieldIsDisabled_Impl(product)).trigger());
        productsAndFormulationEDQM.forEach((product,formulation)->
                add(new VerifyFormulationEDQMValue_Impl(product,formulation)).trigger());


    }
}
