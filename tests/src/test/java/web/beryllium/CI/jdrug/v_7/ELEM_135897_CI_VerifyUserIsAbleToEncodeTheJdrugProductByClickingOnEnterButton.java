package web.beryllium.CI.jdrug.v_7;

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
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnterAndVerifyEncoding_Impl;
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

public class ELEM_135897_CI_VerifyUserIsAbleToEncodeTheJdrugProductByClickingOnEnterButton extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private ProductsGridDto productsGridDto;
    private String productNameAsReported;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_135897_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();
        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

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

    @TmsLinks({@TmsLink("ELEM-135897")})
    @Test(groups = {"Beryllium", "ELEM-135897", "Japan", "Formal", "Sanity", "V7"},
            description = "CI | JDrug Browser -> Verify user is able to encode the JDrug product by clicking on Enter button")
    public void ELEM135897_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.CONCOMITANT, productNameAsReported)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
    }
}