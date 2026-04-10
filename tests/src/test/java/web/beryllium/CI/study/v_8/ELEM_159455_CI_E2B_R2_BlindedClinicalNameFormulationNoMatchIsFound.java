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
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_159455_CI_E2B_R2_BlindedClinicalNameFormulationNoMatchIsFound extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.E2B_ELEM_159455.getName())
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159455_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.PROBIOTIX_VS_PLACEBO_ARM_WHO_PRO_002_WHO_PP_3459029.getStudy();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported("Blinded " + refStudyHierarchyModel.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159455")})
    @Test(groups = {"Beryllium", "ELEM-159455", "Regression", "Formal", "English", "V8"},
            alwaysRun = true, description = "CI | Study Product | E2B R2 | Blinded (Clinical Name) + Formulation missing -> No match found -> Verify study product is not encoded")
    public void ELEM_159455_CI_E2B_R2_BlindedClinicalNameFormulationNoMatchIsFound() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
    }
}

