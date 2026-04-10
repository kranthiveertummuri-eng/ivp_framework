package web.beryllium.CI.study.v_8;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_159450_CI_E2B_R2_BlindedClinicalNameFormulationCombinationMoreThen1MatchIsFound extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.E2B_ELEM_159450.getName())
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159450_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_002_PV_002.getStudy();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .productName(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .clinicalName(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .formulation(StringUtils.EMPTY)
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159450")})
    @Test(groups = {"Beryllium", "ELEM-159450", "Regression", "Formal", "English", "V8"},
            alwaysRun = true, description = "CI | Study Product | E2B R2 | Blinded (Clinical Name) + Formulation combination -> More than 1 matches are found -> Verify study product is encoded with the 1 match data")
    public void ELEM_159450_CI_E2B_R2_BlindedClinicalNameFormulationCombinationMoreThen1MatchIsFound() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }
}

