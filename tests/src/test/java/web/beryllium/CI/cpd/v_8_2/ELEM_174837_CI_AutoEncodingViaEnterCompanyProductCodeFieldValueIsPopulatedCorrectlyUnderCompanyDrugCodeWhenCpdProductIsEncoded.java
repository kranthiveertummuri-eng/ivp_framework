package web.beryllium.CI.cpd.v_8_2;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.api.VerifyProductValueOfCompanyProductCodeFieldFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundCPDProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_174837_CI_AutoEncodingViaEnterCompanyProductCodeFieldValueIsPopulatedCorrectlyUnderCompanyDrugCodeWhenCpdProductIsEncoded extends NoLoginWebTest {
    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;
    private RefProductHierarchyModel refProductHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174837_CI() {

        refProductHierarchyModel = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D6.getProduct();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-174837")})
    @Test(groups = {"Beryllium", "ELEM-174837", "Formal", "English", "V8.2"},
            description = "v8.2 | CI/CP | Auto encoding via enter | CPD | Verify 'Company Product code' field value is populated correctly under company drug code when CPD product is encoded")
    public void ELEM_174837_CI_ManualEncodingCompanyProductCodeFieldValueIsPopulatedCorrectlyUnderCompanyDrugCodeWhenCpdProductIsEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnter_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductValueOfCompanyProductCodeFieldFeature(
                APIPageFactory.getCaseQuery().getCaseNumberByIntakeId(TestContext.getIntakeId()),
                productsGridDto.getProductNameAsReported(),
                refProductHierarchyModel.getCompanyProductCode()
        )).trigger();
    }

}
