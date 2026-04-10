package web.beryllium.CI.jdrug.v_7;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import db.objects.JDrugSnowflake;
import db.models.RefIdfDrugDictModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyJDrugOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendEmail_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;


public class ELEM_122802_CI_VerifyUserIsAbleToAutoEncodeWhenSingleMatchIsFound extends NoLoginWebTest {
    private RefIdfDrugDictModel refIdfDrugDictModel;
    private ProductComponentModel product;
    private ProductsGridDto productInProductsGridDto;
    private EmailDto emailDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_122802_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        emailDto = EmailDto.builder().attachmentFileName("ELEM-122802.pdf").build();

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();

        product = ProductComponentModel.builder()
                .productNameAsReported(refIdfDrugDictModel.getDrugNameBasic())
                .genericName(refIdfDrugDictModel.getGeneralName())
                .jDrugCode(refIdfDrugDictModel.getIdfCode())
                .build();

        productInProductsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refIdfDrugDictModel.getDrugNameBasic())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-122802")})
    @Test(groups = {"Beryllium", "ELEM-122802", "Smoke", "Formal", "Japan", "V7"},
            description = "V7| CI | Japan Case form | Japan User-> JDrug Browser -> Verify user is able to auto encode when single match is found")
    public void ELEM_122802_CI() {
        add(new LoginAndSendEmail_Impl(emailDto, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productInProductsGridDto)).trigger();
        add(new VerifyJDrugOnProductDetailsPage_Impl(product)).trigger();
    }

}
