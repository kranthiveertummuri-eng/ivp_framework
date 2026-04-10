package web.beryllium.CI.study.v8_4;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.LicenseProductTypeSnowflake;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_180299_E2B_R3_OST1_CombinationStudyProductWhenSearchedWithProductNameVerifyProductEncoding extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_180299.getName())
            .build();
    private RefStudyHierarchyModel studyHierarchyModel;
    private ProductsGridDto productsGridDto;
    private ProductComponentModel productModel;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_180299_E2B_R3_OST1_CombinationStudyProductWhenSearchedWithProductNameVerifyProductEncoding() {

        studyHierarchyModel = RefStudySnowflake.WHO_PRO_001_ARM_WHO_PRO_001_PV_018_TEST.getStudy();

        studyGridDto = StudyGridDto.builder()
                .protocolId(studyHierarchyModel.getProtocolNum())
                .coded(true)
                .build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(studyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(studyHierarchyModel.getProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .productCategory(LicenseProductTypeSnowflake.COMBINATION.getLabelLocalized())
                .build();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(studyHierarchyModel.getProductNameLocalized())
                .formulation(studyHierarchyModel.getFormulationLocalized())
                .clinicalName(studyHierarchyModel.getClinicalNameLocalized())
                .genericName(studyHierarchyModel.getGenericNameLocalized())
                .productName(studyHierarchyModel.getProductNameLocalized())
                .approvalName(studyHierarchyModel.getApprovalNameLocalized())
                .licenseProductType(studyHierarchyModel.getLicenseProductType())
                .licenseName(studyHierarchyModel.getLicenseName())
                .build();


    }

    @TmsLinks({@TmsLink("ELEM-180299")})
    @Test(groups = {"Beryllium", "ELEM-180299", "Formal", "English", "V8.4"},
            alwaysRun = true, description = "v8.4 | CI | Study Combination Product | E2B R3 | OST 1 | Study match found | Study product/s when searched with Product Name -> Verify encoding of the study product")
    public void ELEM_180299_E2B_R3_OST1_CombinationStudyProductWhenSearchedWithProductNameVerifyProductEncoding() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();

    }
}
