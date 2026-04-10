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
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Log
public class ELEM_168397_CI_E2B_R2_StudyProductsOST1WhenSearchedWithClinicalName extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-168397")
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductsGridDto productsGridDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_168397_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.getStudyByStudyArmCodeWithLowestStudyArmSeqId(List.of(
                RefStudySnowflake.ABC_001_ARM_003_PV_002,
                RefStudySnowflake.ABC_001_ARM_001_PV_002));

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModel.getProtocolNum())
                .coded(true)
                .build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-168397")})
    @Test(groups = {"Beryllium", "ELEM-168397", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST 1 | Study match found |Study product/s when searched with Clinical Name -> Verify encoding of the products")
    public void ELEM_168397_CI_E2B_R2_StudyProductsOST1WhenSearchedWithClinicalName() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();

    }
}

