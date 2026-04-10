package web.beryllium.CI.jdrug.v_7;

import data.dto.JDrugSearchFieldsDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import db.objects.JDrugSnowflake;
import db.models.RefIdfDrugDictModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundJDrugProductViaManualFlow_Impl;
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

public class ELEM_131392_CI_VerifyUserIsAbleToEncodeJdrugProduct extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private JDrugSearchFieldsDto jDrugSearchFieldsDto;
    private ProductsGridDto productsGridDto;
    private String productNameAsReported;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_131392_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();
        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

        jDrugSearchFieldsDto = JDrugSearchFieldsDto.builder()
                .jDrugCode(refIdfDrugDictModel.getIdfCode())
                .productName(refIdfDrugDictModel.getDrugNameBasic())
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productNameAsReported)
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(LocalizationUtils.translate(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized()))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-131392")})
    @Test(groups = {"Beryllium", "ELEM-131392", "Japan", "Formal", "Sanity", "Smoke", "V7"},
            description = "CI/CP | JDrug Browser | Verify user is able to encode JDrug product")
    public void ELEM131392_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeFirstFoundJDrugProductViaManualFlow_Impl(productNameAsReported, jDrugSearchFieldsDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
    }
}