package web.beryllium.CI.cpd.v_8_2;

import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCPDProductSearchResultsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_174855_CI_VerifyUserShouldBeAbleToSeeResultsBasedOnCompanyProductCodeValueWithOtherInputSearchCriteriaValues extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private RefProductHierarchyModel refProductHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174855_CI() {
        refProductHierarchyModel = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D6.getProduct();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .name(refProductHierarchyModel.getApprovalName())
                .companyProductCode(refProductHierarchyModel.getCompanyProductCode())
                .build();


        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174855")})
    @Test(groups = {"Beryllium", "ELEM-174855", "Formal", "English", "V8.2"},
            description = "v8.2 | CI/CP | CPD | Verify user should be able to see results based on 'Company Product code' value with other input search criteria values")
    public void ELEM_174855_CI_VerifyUserShouldBeAbleToSeeResultsBasedOnCompanyProductCodeValueWithOtherInputSearchCriteriaValues() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SearchForCPDProduct_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto)).trigger();
    }

}
