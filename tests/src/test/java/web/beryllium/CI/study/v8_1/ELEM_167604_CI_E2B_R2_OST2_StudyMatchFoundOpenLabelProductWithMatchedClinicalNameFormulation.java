package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_167604_CI_E2B_R2_OST2_StudyMatchFoundOpenLabelProductWithMatchedClinicalNameFormulation extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-167604_latest")
            .build();
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;

    private ProductsGridDto productsGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModelOpenLabelProduct;
    private ProductComponentModel productModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167604_CI_E2B_R2_OST2_StudyMatchFoundOpenLabelProductWithMatchedClinicalNameFormulation() {
        refStudyHierarchyModelOpenLabelProduct = RefStudySnowflake.IVP_001_ARM_018_PV_014.getStudy();
        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModelOpenLabelProduct.getProtocolNum())
                .coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModelOpenLabelProduct.getStudyArmNameLocalized())
                .coded(true)
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModelOpenLabelProduct.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.COMPANY_SUSPECT.getLabelLocalized())
                .build();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModelOpenLabelProduct.getClinicalNameLocalized())
                .formulation(refStudyHierarchyModelOpenLabelProduct.getFormulationLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167604")})
    @Test(groups = {"Beryllium", "ELEM-167604", "Regression", "Sanity", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST - 2|Study match found |Open label study product/s with matched clinical name & formulation from study browser -> Verify encoding of the products")
    public void ELEM_167604_CI_E2B_R2_OST2_StudyMatchFoundOpenLabelProductWithMatchedClinicalNameFormulation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();

    }
}

