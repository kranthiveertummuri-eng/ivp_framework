package web.beryllium.CI.study.v_8_4;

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
import data.picklists.ProductCategorySnowflake;
import data.picklists.ProductIdentifierSnowflake;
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
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_180303_CI_E2B_R2_StudyMatchFoundOpenLabelStudyComboProductWithMatchedClinicalNameFormulationFromStudyBrowser extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_ELEM_180303.getName()).build();
    private ProductsGridDto studyProductDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductComponentModel productComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_180303_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.OXYGEN_MASK_ARM_VAL_83_1_PV_018_TEST.getStudy();

        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModel.getProtocolNum())
                .coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        studyProductDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getClinicalNameLocalized())
                .productCategory(ProductCategorySnowflake.COMBINATION.getLabelLocalized())
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED).productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(studyProductDto.getProductNameAsReported())
                .formulation(refStudyHierarchyModel.getFormulationLocalized())
                .clinicalName(refStudyHierarchyModel.getClinicalNameLocalized())
                .genericName(refStudyHierarchyModel.getGenericNameLocalized())
                .productName(refStudyHierarchyModel.getProductNameLocalized())
                .approvalName(refStudyHierarchyModel.getApprovalNameLocalized())
                .licenseProductType(refStudyHierarchyModel.getLicenseProductType())
                .licenseName(refStudyHierarchyModel.getLicenseName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-180303")})
    @Test(groups = {"Beryllium", "ELEM-180303", "Formal", "English", "V8.3"}, alwaysRun = true,
            description = "v8.4 | CI | Study Combination Product | E2B R2 | OST - 2| Study match found | Open label study combo product with matched clinical name & formulation from study browser -> Verify encoding of the study product")
    public void ELEM_180303_CI_E2B_R2_StudyMatchFoundOpenLabelStudyComboProductWithMatchedClinicalNameFormulationFromStudyBrowser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productComponentModel)).trigger();

    }
}

