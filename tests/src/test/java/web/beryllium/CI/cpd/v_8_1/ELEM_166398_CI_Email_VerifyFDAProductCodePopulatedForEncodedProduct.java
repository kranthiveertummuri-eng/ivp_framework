package web.beryllium.CI.cpd.v_8_1;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

public class ELEM_166398_CI_Email_VerifyFDAProductCodePopulatedForEncodedProduct extends NoLoginWebTest {
    private EmailDto emailDto;

    private ProductComponentModel productComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166398_CI_E2B_R2() {
        emailDto = EmailDto.builder().attachmentFileName("CIOMS_ELEM_166398.pdf").build();

        RefProductHierarchyModel product = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D_FR6.getProduct();
        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_FR)
                .procode(product.getFdaProductCode())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166398")})
    @Test(groups = {"Beryllium", "ELEM-166398", "Formal", "English", "V8.1"},
            description = "CI | CPD | CIOMS | Verify when device product is encoded from CPD browser then system should auto populate the field 'FDA Product Code'")
    public void ELEM_166398_CI_Email_VerifyFDAProductCodePopulatedForEncodedProduct2() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName())).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();
    }
}