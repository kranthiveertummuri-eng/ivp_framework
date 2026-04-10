package web.beryllium.CI.whodd.v_8;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

public class ELEM_159750_CI_Email_VerifyMpidUnderProductSection extends NoLoginWebTest {
    private EmailDto emailDto;

    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159750_CI_E2B_Email_VerifyMpidUnderProductSection() {
        emailDto = EmailDto.builder().attachmentFileName("CIOMS_ELEM-159750.pdf").build();

        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ABESIRA_3485922.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159750")})
    @Test(groups = {"Beryllium", "ELEM-159750", "Formal", "English", "V8"},
            description = "V8 | CI | CIOMS | Verify user is able to see field labeled 'MPID' under Product section with value populated against it")
    public void ELEM_159750_CI_Email_VerifyMpidUnderProductSection_TC() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}