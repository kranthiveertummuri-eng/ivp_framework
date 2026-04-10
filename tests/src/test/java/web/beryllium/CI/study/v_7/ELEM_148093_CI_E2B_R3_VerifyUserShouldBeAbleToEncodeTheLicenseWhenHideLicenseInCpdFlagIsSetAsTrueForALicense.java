package web.beryllium.CI.study.v_7;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyHideLicenseInCpdValue_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;
import web.salesforce.NoLoginWebTest;

public class ELEM_148093_CI_E2B_R3_VerifyUserShouldBeAbleToEncodeTheLicenseWhenHideLicenseInCpdFlagIsSetAsTrueForALicense extends NoLoginWebTest {
    private final String attachmentName = "R3-ELEM_147117_(1)";
    private String sourceFileNameModified;
    private RefProductHierarchyModel mainProduct;
    private ProductsGridDto productInProductsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_148093_CI_E2B_R3() {
        mainProduct = RefProductSnowflake.ASTHMA_INHALER_PV_012LIC_003_COVID1_US7.getProduct();
        productInProductsGridDto = ProductsGridDto.builder()
                .productNameAsReported(mainProduct.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        executeBeforeClass(this.getClass(),
                () -> {
                    sourceFileNameModified = E2BUtil.sendE2BAttachmentR3ToCompute(attachmentName);
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CI_CP_EU_USER, SfAppName.CASE_INTAKE);
                    TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(sourceFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXL, TimeUtils.TIMEOUT_XL);
                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_148093_CI_E2B_R3() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs();
        });
    }

    @TmsLinks({@TmsLink("ELEM-148093")})
    @Test(groups = {"Beryllium", "ELEM-148093", "Formal", "Regression", "Sanity", "English", "V7.2"},
            description = "CI | Study | E2B R3 | Verify user should be able to encode the license when \"hide_license_in_cpd\" flag is set as true for a license")
    public void ELEM148093_CI() {
        add(new VerifyHideLicenseInCpdValue_Impl(mainProduct, true)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(sourceFileNameModified))).trigger();
        add(new VerifyProductInProductsGrid_Impl(productInProductsGridDto)).trigger();
    }

}
