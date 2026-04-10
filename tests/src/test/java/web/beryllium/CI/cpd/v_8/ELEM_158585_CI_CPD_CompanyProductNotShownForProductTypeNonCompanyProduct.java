package web.beryllium.CI.cpd.v_8;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_158585_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.ACAM2000;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;

public class ELEM_158585_CI_CPD_CompanyProductNotShownForProductTypeNonCompanyProduct extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158585_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .name(WONDER_DRUG_US)
                .productType(UIStrings.NON_COMPANY_PRODUCT)
                .productTypes(List.of(UIStrings.NON_COMPANY_PRODUCT,UIStrings.COMPANY_PRODUCT))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-158585")})
    @Test(groups = {"Beryllium", "ELEM-158585", "English", "Formal", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | CPD Browser | Verify company products will not appear when Non-Company Products " +
            "filter is selected from 'Product Type' field")
    public void ELEM_158585_CI_CPD_CompanyProductNotShownForProductTypeNonCompanyProduct_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_158585_Impl(cpdSearchFieldsForDto)).trigger();

    }
}
