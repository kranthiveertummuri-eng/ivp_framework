package web.beryllium.CP.cpd.v_8;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_158563_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_158585_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.ACAM2000;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;

public class ELEM_158585_CP_CPD_CompanyProductNotShownForProductTypeNonCompanyProduct extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158585_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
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
    public void ELEM_158585_CP_CPD_CompanyProductNotShownForProductTypeNonCompanyProduct_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_158585_Impl(cpdSearchFieldsForDto)).trigger();
    }
}