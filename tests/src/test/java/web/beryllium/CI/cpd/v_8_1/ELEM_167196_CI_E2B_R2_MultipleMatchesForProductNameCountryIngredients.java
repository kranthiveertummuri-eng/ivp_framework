package web.beryllium.CI.cpd.v_8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.UiStringUtils;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_167196_CI_E2B_R2_MultipleMatchesForProductNameCountryIngredients extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM__167196_")
            .build();

    private RefProductHierarchyModel refProductHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167196_CI_E2B_R2() {
        refProductHierarchyModel = RefProductSnowflake.IVP_PRODUCT_1_PV_014LIC_0645.getProduct();
        //system should pick variation with smallest strength and delete from intake record for concentration/ concentration unit.
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productName(refProductHierarchyModel.getProductNameLocalized())
                .genericName(refProductHierarchyModel.getGenericNameLocalized())
                .formulation(refProductHierarchyModel.getFormulationLocalized())
                .concentration("")
                .concentrationUnit("")
                .licenseCountryRegion(refProductHierarchyModel.getCountryRegionResultsLocalized())
                .approvalName(refProductHierarchyModel.getApprovalName())
                .licenseNumber(refProductHierarchyModel.getLicenseNumber())
                .licenseName(refProductHierarchyModel.getLicenseName())
                .substances(UiStringUtils.convertDelimitedStringIntoList(refProductHierarchyModel.getIngredientNameLocalized(), UiStringUtils.CPD_SUBSTANCES_DELIMITER))
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167196")})
    @Test(groups = {"Beryllium", "ELEM-167196", "Formal", "Sanity", "English", "V8.1"},
            description = "V8.1 | CI | CPD | E2B R2 | 1st step -> Medicinal Product name + Country where the Drug was obtained -> Single match is found -> Verify product encoding")
    public void ELEM_167196_CI_E2B_R2_MultipleMatchesForProductNameCountryIngredients() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }

}