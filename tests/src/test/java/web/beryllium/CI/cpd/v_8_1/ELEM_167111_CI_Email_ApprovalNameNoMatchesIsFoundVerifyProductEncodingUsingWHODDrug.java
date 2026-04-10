package web.beryllium.CI.cpd.v_8_1;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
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

public class ELEM_167111_CI_Email_ApprovalNameNoMatchesIsFoundVerifyProductEncodingUsingWHODDrug extends NoLoginWebTest {
    private EmailDto emailDto;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167111_CI_Email_SingleMatchForCountryAndApprovalName() {
        emailDto = EmailDto.builder().attachmentFileName("CIOMS_ELEM-167111-1.pdf").build();

        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.AMOX_1914594.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .countryWhereDrugWasObtained(vwRefWhodrugMpDetailsModel.getCountyName())
                .drugAuthorizationCountry(vwRefWhodrugMpDetailsModel.getCountyName())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(this.productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.NON_COMPANY_SUSPECT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167111")})
    @Test(groups = {"Beryllium", "ELEM-167111", "Formal", "Sanity", "English", "V8.1"},
            description = "V8.1 | CI | CPD Auto Encoding | CIOMS | Step 9 > Country + Approval Name -> No matches is found -> Verify product encoding using WHOD Drug")
    public void ELEM_167111_CI_Email_ApprovalNameNoMatchesIsFoundVerifyProductEncodingUsingWHODDrug() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName(), true, true)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}