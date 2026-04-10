package web.beryllium.CI.cpd.v_8_1;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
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

import java.util.List;

public class ELEM_167310_CI_Email_CountryApprovalNameRegionMultipleMatchesAreFound extends NoLoginWebTest {
    private EmailDto emailDto;

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167310_CI_Email() {
        emailDto = EmailDto.builder().attachmentFileName("CIOMS_ELEM-167310.pdf").build();
        refProductHierarchyModel = RefProductSnowflake.getProductByProductCodeWithLowestLicenseSeqId(List.of(
                RefProductSnowflake.A_D_WHO_PP_3374917LIC_WHO_MP_33734885,
                RefProductSnowflake.A_D_WHO_PP_3374916LIC_WHO_MP_33734905));
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .countryWhereDrugWasObtained("")
                .drugAuthorizationCountry("")
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .licenseCodeType(refProductHierarchyModel.getLicenseCodeTypeLocalized())
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167310")})
    @Test(groups = {"Beryllium", "ELEM-167310", "Formal", "English", "V8.1"},
            description = "V8.1 | CI | CPD Auto Encoding | CIOMS | Step 2 > Country + Approval Name + Formulation(Unknown(Nos)) -> Multiple matches are found -> Verify product encoding")
    public void ELEM_167310_CI_Email_CountryApprovalNameRegionMultipleMatchesAreFound() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName(), true, true)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}