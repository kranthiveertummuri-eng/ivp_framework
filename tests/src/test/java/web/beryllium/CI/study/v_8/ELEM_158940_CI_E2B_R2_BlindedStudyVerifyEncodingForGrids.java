package web.beryllium.CI.study.v_8;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.DosageComponentModel;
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
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Log
public class ELEM_158940_CI_E2B_R2_BlindedStudyVerifyEncodingForGrids extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.E2B_ELEM_158940_R2.getName())
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductComponentModel concomitantProductModel;
    private ProductsGridDto studyProductGridDto;
    private ProductsGridDto concomitantProductGridDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private String productIndication = "Cutaneous small vessel vasculitis";
    private String startDate = "18-MAR-2020";
    private String endDate = "17-FEB-2021";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158940_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.getStudyByStudyArmCodeWithLowestStudyArmSeqId(List.of(
                RefStudySnowflake.ABC_001_ARM_003_PV_002,
                RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_003_PV_009,
                RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_002_PV_002));
        studyProductGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getBlindedProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        concomitantProductModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.ASPIRIN)
                .indications(List.of(productIndication))
                .dosageModel(DosageComponentModel.builder().startDate(startDate).endDate(endDate).build())
                .build();

        concomitantProductGridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.ASPIRIN)
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productType(ProductTypeSnowflake.CONCOMITANT.getLabelLocalized())
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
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

    @TmsLinks({@TmsLink("ELEM-158940")})
    @Test(groups = {"Beryllium", "ELEM-158940", "Regression", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI | Study Browser - Auto-encoding | E2B R2 | Study + Undefined Study Arm " +
            "+ Blinded Product + Concomitant Product combination provided > Check the encoding for the given grids")
    public void ELEM_158940_CI_E2B_R2_BlindedStudyVerifyEncodingForGrids() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(concomitantProductGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(concomitantProductModel)).trigger();
    }
}

