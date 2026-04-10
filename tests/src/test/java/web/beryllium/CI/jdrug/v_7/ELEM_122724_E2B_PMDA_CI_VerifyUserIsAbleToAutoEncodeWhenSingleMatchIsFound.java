package web.beryllium.CI.jdrug.v_7;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.picklists.ProductIdentifierSnowflake;
import data.enums.salesforce.SfAppName;
import db.objects.JDrugSnowflake;
import db.models.RefIdfDrugDictModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyJDrugOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_122724_E2B_PMDA_CI_VerifyUserIsAbleToAutoEncodeWhenSingleMatchIsFound extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.PMDA)
            .xmlName("PMDA_ELEM-122724-1")
            .build();
    private ProductsGridDto productsGridDto;
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private ProductComponentModel product;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_122724_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        refIdfDrugDictModel = JDrugSnowflake.idf_111540001.getProduct();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refIdfDrugDictModel.getDrugNameBasic())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(LocalizationUtils.translate(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized()))
                .build();
        product = ProductComponentModel.builder()
                .productNameAsReported(refIdfDrugDictModel.getDrugNameBasic())
                .genericName(refIdfDrugDictModel.getGeneralName())
                .jDrugCode(refIdfDrugDictModel.getIdfCode())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-122724")})
    @Test(groups = {"Beryllium", "ELEM-122724", "Smoke", "Japan", "V7"},
            description = "ELEM-122724 V7| CI | E2B: PMDA | Japan User-> JDrug Browser -> Verify user is able to auto encode when single match is found")
    public void ELEM_122724_Impl() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyJDrugOnProductDetailsPage_Impl(product)).trigger();

    }

}
