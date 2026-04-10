package customconfig.tenantoption.PRODUCT_ENCODING.FORMULATION_MATCHING_OPTION._3.beryllium.ci.cpd.v_8_1;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

public class ELEM_167115_CI_Email_CountryApprovalNameMultipleMatchesAreFoundEncodingFailed extends NoLoginWebTest {
    private EmailDto emailDto;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167115_CI_Email() {
        emailDto = EmailDto.builder().attachmentFileName("CIOMS_ELEM_167115.pdf").build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.PREFILLED_SYRINGE_INJECTION)
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167115")})
    @Test(groups = {"ELEM-167115", "Formal", "English", "V8.1"},
            description = "V8.1 | CI | CPD Auto Encoding | CIOMS | Step 2 > Country + Approval Name -> Multiple matches are found (No Unknown Form.) -> Verify product encoding failed")
    public void ELEM_167115_CI_Email_CountryApprovalNameMultipleMatchesAreFoundEncodingFailed() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName(), true, true)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
    }

}