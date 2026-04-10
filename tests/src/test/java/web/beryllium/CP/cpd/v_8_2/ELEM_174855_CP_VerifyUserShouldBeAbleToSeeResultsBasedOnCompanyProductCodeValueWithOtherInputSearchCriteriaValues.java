package web.beryllium.CP.cpd.v_8_2;

import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCPDProductSearchResultsGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_174855_CP_VerifyUserShouldBeAbleToSeeResultsBasedOnCompanyProductCodeValueWithOtherInputSearchCriteriaValues extends NoLoginWebTest {

    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private RefProductHierarchyModel refProductHierarchyModel;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174855_CP() {
        refProductHierarchyModel = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D6.getProduct();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .name(refProductHierarchyModel.getApprovalName())
                .companyProductCode(refProductHierarchyModel.getCompanyProductCode())
                .build();


        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174855")})
    @Test(groups = {"Beryllium", "ELEM-174855", "Formal", "English", "V8.2"},
            description = "v8.2 | CI/CP | CPD | Verify user should be able to see results based on 'Company Product code' value with other input search criteria values")
    public void ELEM_174855_CP_VerifyUserShouldBeAbleToSeeResultsBasedOnCompanyProductCodeValueWithOtherInputSearchCriteriaValues() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new SearchForCPDProduct_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto)).trigger();
    }

}
