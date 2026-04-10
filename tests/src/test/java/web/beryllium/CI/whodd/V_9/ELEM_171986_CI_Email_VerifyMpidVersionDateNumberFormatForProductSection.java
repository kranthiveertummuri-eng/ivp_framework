package web.beryllium.CI.whodd.V_9;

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
import domain.web.featuresimpl.salesforce.login.LoginAndSendEmail_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_171986_CI_Email_VerifyMpidVersionDateNumberFormatForProductSection extends NoLoginWebTest {
    private EmailDto emailDto;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171986_CI_Email_VerifyMpidVersionDateNumberFormatForProductSection() {

        emailDto = EmailDto.builder().attachmentFileName("CIOMS_ELEM_171986.pdf").build();

        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ARDEYBRONCHOL_2291963.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpidVersionDateNumber(vwRefWhodrugMpDetailsModel.getWhoDrugDateVersion())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171986")})
    @Test(groups = {"Beryllium", "ELEM-171986", "Formal", "Sanity", "English", "V9"},
            description = "V9 | CI | CIOMS | WHODD | Product section -> Verify MPID Version Date/Number field should be populated correctly when user encodes WHODD product having MPID value")
    public void ELEM_171986_CI_Email_VerifyMpidVersionDateNumberFormatForProductSection() {
        add(new LoginAndSendEmail_Impl(emailDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName(), false, true)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}