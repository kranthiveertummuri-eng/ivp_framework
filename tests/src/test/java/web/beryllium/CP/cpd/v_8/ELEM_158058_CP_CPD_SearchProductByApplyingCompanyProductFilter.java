package web.beryllium.CP.cpd.v_8;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_158058_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.APPROVAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.COUNTRY_REGION__COMPANY_PRODUCT_DICTIONARY__RESULTS;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__COMPANY_PRODUCT_DICTIONARY__RESULTS;

public class ELEM_158058_CP_CPD_SearchProductByApplyingCompanyProductFilter extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private List<String> expectedColumns;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158058_CP() {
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
                .productType(UIStrings.COMPANY_PRODUCT)
                .build();

        expectedColumns = List.of(
                APPROVAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                INGREDIENTS__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                FORMULATION__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                STRENGTH_UNIT__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                COUNTRY_REGION__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                LICENSE_TYPE__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel());

    }

    @TmsLinks({@TmsLink("ELEM-158058")})
    @Test(groups = {"Beryllium", "ELEM-158058", "English", "Formal", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | CPD Browser | Verify user is able to search product by applying \"Company Product\" filter")
    public void ELEM_158058_CP_CPD_SearchProductByApplyingCompanyProductFilter_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new SearchForCPDProduct_Impl(cpdSearchFieldsForDto)).trigger();
        add(new ELEM_158058_Impl(cpdSearchFieldsForDto,expectedColumns)).trigger();
    }
}