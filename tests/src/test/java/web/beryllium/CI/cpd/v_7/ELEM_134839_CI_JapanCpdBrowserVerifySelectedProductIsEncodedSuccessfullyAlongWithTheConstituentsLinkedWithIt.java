package web.beryllium.CI.cpd.v_7;

import data.dto.CPDSearchFieldsForDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import db.objects.RefProductSnowflake;
import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundCPDProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyLinkedConstituents_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_134839_CI_JapanCpdBrowserVerifySelectedProductIsEncodedSuccessfullyAlongWithTheConstituentsLinkedWithIt extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private RefProductHierarchyModel refProductHierarchyModel;
    private String productNameAsReported;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private ProductsGridDto productsGridDto;
    private List<String> constituents;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_134839_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        refProductHierarchyModel = RefProductSnowflake.WONDER_DRUG_PV_018LIC_068_JP10.getProduct();
        productNameAsReported = refProductHierarchyModel.getApprovalName();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .name(refProductHierarchyModel.getApprovalName())
                .country(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .licenseProductTypes(List.of(refProductHierarchyModel.getLicenseProductTypeLocalized()))
                .build();


        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productNameAsReported)
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(LocalizationUtils.translate(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized()))
                .build();
        constituents = refProductHierarchyModel.getConstituentsPartNamesLocalized();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-134839")})
    @Test(groups = {"Beryllium", "ELEM-134839", "Japan", "Regression", "Formal", "Smoke", "V7"},
            description = "CI/CP | Japan | CPD Browser -> Verify Selected Product is encoded successfully along with the constituents linked with it")
    public void ELEM134839_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeFirstFoundCPDProductViaManualFlow_Impl(productNameAsReported, cpdSearchFieldsForDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyLinkedConstituents_Impl(productsGridDto, constituents)).trigger();
    }

}
