package web.beryllium.CI.cpd.v_8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.ReEncodeProductViaEnter_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_159743_CI_CPD_ReEncodingaCountry_EncodedProduct_VerifyDacAndCo extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private ProductComponentModel originalProductModel;
    private ProductComponentModel newProductModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159743_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        originalProductModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .drugAuthorizationCountry(CountrySnowflake.US.getLabelLocalized())
                .countryWhereDrugWasObtained(CountrySnowflake.US.getLabelLocalized())
                .build();

        newProductModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_VACCINE_WORLDWIDE)
                .drugAuthorizationCountry(CountrySnowflake.US.getLabelLocalized())
                .countryWhereDrugWasObtained(CountrySnowflake.US.getLabelLocalized())
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-159743")})
    @Test(groups = {"Beryllium", "ELEM-159743", "English", "Sanity", "V8"},
            alwaysRun = true, description = "CI | CPD | Re-encoding a country-encoded product > a region-encoded product -> Verify 'Drug authorization country' and 'Country where drug was obtained'")
    public void ELEM_159743_CI_CPD_ReEncodingaCountry_EncodedProduct_VerifyDacAndCo() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnter_Impl(originalProductModel.getProductNameAsReported())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(originalProductModel))).trigger();
        add(new ReEncodeProductViaEnter_Impl(originalProductModel.getProductNameAsReported(), newProductModel.getProductNameAsReported())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(newProductModel))).trigger();


    }
}
