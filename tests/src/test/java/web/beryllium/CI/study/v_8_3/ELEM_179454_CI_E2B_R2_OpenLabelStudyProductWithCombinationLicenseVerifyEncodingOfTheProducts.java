package web.beryllium.CI.study.v_8_3;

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
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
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
public class ELEM_179454_CI_E2B_R2_OpenLabelStudyProductWithCombinationLicenseVerifyEncodingOfTheProducts extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder().e2bType(E2bType.R2_PVI).xmlName("PVI_ELEM-179454").build();
    private ProductsGridDto studyProductDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductComponentModel productModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_179454_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.getStudyByStudyArmCodeWithLowestStudyArmSeqId(List.of(
                RefStudySnowflake.ZZPAG004_TEMP_20240826_114558,
                RefStudySnowflake.ZZPAG004_TEMP_20240826_131503
        ));

        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModel.getProtocolNum())
                .coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        studyProductDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED).productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(studyProductDto.getProductNameAsReported())
                .productName(refStudyHierarchyModel.getProductNameLocalized())
                .clinicalName(refStudyHierarchyModel.getClinicalNameLocalized())
                .genericName(refStudyHierarchyModel.getGenericNameLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-179454")})
    @Test(groups = {"Beryllium", "ELEM-179454", "Sanity", "Formal", "English", "V8.3"}, alwaysRun = true,
            description = "V8.3 | CI | Study Browser | E2B PVI | Study match found | Open Label Study product with combination license -> Verify encoding of the products")
    public void ELEM_179454_CI_E2B_R2_OpenLabelStudyProductWithCombinationLicenseVerifyEncodingOfTheProducts() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }
}

