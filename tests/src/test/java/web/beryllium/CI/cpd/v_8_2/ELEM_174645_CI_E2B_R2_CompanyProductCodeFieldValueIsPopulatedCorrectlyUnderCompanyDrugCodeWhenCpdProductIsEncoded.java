package web.beryllium.CI.cpd.v_8_2;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.api.VerifyProductValueOfCompanyProductCodeFieldFeature;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_174645_CI_E2B_R2_CompanyProductCodeFieldValueIsPopulatedCorrectlyUnderCompanyDrugCodeWhenCpdProductIsEncoded extends NoLoginWebTest {

    private ProductsGridDto productsGridDto;
    private RefProductHierarchyModel refProductHierarchyModel;

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_ELEM_174645.getName())
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174645() {
        refProductHierarchyModel = RefProductSnowflake.FRESH_AND_MINTY_TOOTHPASTE_PV_009LIC_0335.getProduct();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174645")})
    @Test(groups = {"Beryllium", "ELEM-174645", "Formal", "English", "V8.2"},
            description = "v8.2 | CI | E2B R2 | CPD | Verify 'Company Product code' field value is populated correctly under company drug code when CPD product is encoded")
    public void ELEM_174645_CI_E2B_R2_CompanyProductCodeFieldValueIsPopulatedCorrectlyUnderCompanyDrugCodeWhenCpdProductIsEncoded() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductValueOfCompanyProductCodeFieldFeature(
                APIPageFactory.getCaseQuery().getCaseNumberByIntakeId(TestContext.getIntakeId()),
                productsGridDto.getProductNameAsReported(),
                refProductHierarchyModel.getCompanyProductCode()
        )).trigger();
    }

}
