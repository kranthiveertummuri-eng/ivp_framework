package web.beryllium.CI.study.v_8_3;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.DosageComponentModel;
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
public class ELEM_168250_CI_E2B_R2_BlindedStudyProductsWithMultiplePrimaryImpTrueVerifyEncodingOfTheProducts extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder().e2bType(E2bType.R2).xmlName("R2_FDA_ELEM-168250").build();
    private final List<DosageComponentModel> dosages = List.of(
            DosageComponentModel.builder().startDate("05-AUG-2021").build(),
            DosageComponentModel.builder().startDate("26-AUG-2021").build(),
            DosageComponentModel.builder().startDate("05-AUG-2021").build()
    );

    private ProductComponentModel blindedProductModel;
    private ProductsGridDto blindedStudyProductDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModelBlindedProduct;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_168250_CI_E2B_R2() {
        refStudyHierarchyModelBlindedProduct = RefStudySnowflake.getStudyByStudyArmCodeWithLowestStudyArmSeqId(List.of(
                RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_002_PV_002,
                RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_003_PV_009));
        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModelBlindedProduct.getProtocolNum())
                .coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModelBlindedProduct.getStudyArmNameLocalized())
                .coded(true)
                .build();

        blindedStudyProductDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModelBlindedProduct.getBlindedProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED).productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        blindedProductModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModelBlindedProduct.getBlindedProductNameLocalized())
                .dosages(dosages)
                .build();


    }

    @TmsLinks({@TmsLink("ELEM-168250")})
    @Test(groups = {"Beryllium", "ELEM-168250", "Sanity", "Formal", "English", "V8.3"}, alwaysRun = true,
            description = "V8.3 | CI | Study Browser | E2B R2 | Study match found |Blinded study products with multiple primary IMP true-> Verify encoding of the products")
    public void ELEM_168250_CI_E2B_R2_BlindedStudyProductsWithMultiplePrimaryImpTrueVerifyEncodingOfTheProducts() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(blindedStudyProductDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(blindedProductModel)).trigger();
    }
}

