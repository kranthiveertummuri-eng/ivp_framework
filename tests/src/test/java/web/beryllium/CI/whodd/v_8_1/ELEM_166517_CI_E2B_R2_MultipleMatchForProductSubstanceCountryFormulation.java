package web.beryllium.CI.whodd.v_8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.FormulationSnowflake;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.StrengthUnitSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_166517_CI_E2B_R2_MultipleMatchForProductSubstanceCountryFormulation extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-166517")
            .build();

    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166517_CI_E2B_R2_MultiMatchForCountryAndApprovalName() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.GRAZAX_4202877.getProduct();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .countryWhereDrugWasObtained(vwRefWhodrugMpDetailsModel.getCountyName())
                .formulation(FormulationSnowflake.getByCode(vwRefWhodrugMpDetailsModel.getIvpFormulationId()).getLabelLocalized())
                .concentration(vwRefWhodrugMpDetailsModel.getIvpStrength())
                .concentrationUnit(StrengthUnitSnowflake.getByValueKey(vwRefWhodrugMpDetailsModel.getIvpStrengthUnit()).getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166517")})
    @Test(groups = {"Beryllium", "ELEM-166517", "Formal",  "English", "V8.1"},
            description = "V8.1 | WHODD | E2B R2 | Auto encoding is successful -> Verify Formulation & Strength / Strength Unit from WHO drug dictionary is populated on CSR Form based on the mapping between WHODD/IVP values")
    public void ELEM_166517_CI_E2B_R2_MultiMatchForCountryAndApprovalName() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();


    }

}