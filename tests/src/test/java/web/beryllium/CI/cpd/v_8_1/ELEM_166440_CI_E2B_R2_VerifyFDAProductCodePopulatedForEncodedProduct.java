package web.beryllium.CI.cpd.v_8_1;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_166440_CI_E2B_R2_VerifyFDAProductCodePopulatedForEncodedProduct extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-166440")
            .build();

    private ProductComponentModel productComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166440_CI_E2B_R2() {
        RefProductHierarchyModel product = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D_FR6.getProduct();
        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_FR)
                .procode(product.getFdaProductCode())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166440")})
    @Test(groups = {"Beryllium", "ELEM-166440", "Formal", "English", "V8.1"},
            description = "CI | CPD | E2B R2 | Verify when device product is encoded from CPD browser then system should auto populate the field 'FDA Product Code'")
    public void ELEM_166440_CI_E2B_R2_VerifyFDAProductCodePopulatedForEncodedProduct() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_EU_USER1)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_EU_USER1)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();
    }
}